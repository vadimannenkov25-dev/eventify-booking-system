package com.eventify.backend.service.impl;

import com.eventify.backend.dto.booking.BookingResponseDto;
import com.eventify.backend.dto.booking.CreateBookingRequestDto;
import com.eventify.backend.dto.booking.PageableBookingResponseDto;
import com.eventify.backend.dto.booking.UpdateBookingRequestDto;
import com.eventify.backend.dto.notification.BookingCancelledNotificationDto;
import com.eventify.backend.dto.notification.BookingConfirmedNotificationDto;
import com.eventify.backend.dto.notification.NotificationEvent;
import com.eventify.backend.dto.other.NotificationType;
import com.eventify.backend.dto.pageable.PageableDto;
import com.eventify.backend.entity.BookingEntity;
import com.eventify.backend.entity.EventEntity;
import com.eventify.backend.entity.UserEntity;
import com.eventify.backend.handler.exception.auth.UserNotFoundException;
import com.eventify.backend.handler.exception.booking.BookingAlreadyConfirmedException;
import com.eventify.backend.handler.exception.booking.BookingNotFoundException;
import com.eventify.backend.handler.exception.booking.NotEnoughTicketsException;
import com.eventify.backend.handler.exception.event.EventNotFoundException;
import com.eventify.backend.mapper.BookingMapper;
import com.eventify.backend.notification.NotificationDispatcher;
import com.eventify.backend.repository.BookingRepository;
import com.eventify.backend.repository.EventRepository;
import com.eventify.backend.repository.UserRepository;
import com.eventify.backend.security.currentuser.CurrentUser;
import com.eventify.backend.service.BookingService;
import com.eventify.backend.service.specification.BookingSpecifications;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class BookingServiceImpl implements BookingService {

    private final NotificationDispatcher notificationDispatcher;
    private final BookingRepository bookingRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final CurrentUser currentUser;
    private final BookingMapper bookingMapper;

    @Override
    @PreAuthorize("isAuthenticated()")
    @Transactional(readOnly = true)
    public List<BookingResponseDto> getMyBookings() {
        return bookingRepository.findAllByUserId(currentUser.getId())
                .stream()
                .map(bookingMapper::toDto)
                .toList();
    }

    @Override
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public BookingResponseDto createBooking(CreateBookingRequestDto request) {
        EventEntity event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new EventNotFoundException(request.getEventId()));

        if (event.getAvailableTickets() < request.getTicketCount()) {
            throw new NotEnoughTicketsException();
        }

        UserEntity user = userRepository.findById(currentUser.getId())
                .orElseThrow(UserNotFoundException::new);

        BookingEntity booking = new BookingEntity();
        booking.setUser(user);
        booking.setEvent(event);
        booking.setCustomerEmail(user.getEmail());
        booking.setTicketCount(request.getTicketCount());
        booking.setCreatedAt(OffsetDateTime.now());
        booking.setExpiryTime(OffsetDateTime.now().plusMinutes(15));
        booking.setConfirmed(false);

        event.setAvailableTickets(
                event.getAvailableTickets() - request.getTicketCount()
        );

        bookingRepository.save(booking);

        return toDto(booking);
    }

    @Override
    @PreAuthorize("hasRole('USER') and @bookingSecurity.isOwner(#id)")
    public BookingResponseDto updateBooking(Long id, UpdateBookingRequestDto request) {
        BookingEntity booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        if (booking.isConfirmed()) {
            throw new BookingAlreadyConfirmedException();
        }

        int diff = request.getTicketCount() - booking.getTicketCount();
        EventEntity event = booking.getEvent();

        if (diff > 0 && event.getAvailableTickets() < diff) {
            throw new NotEnoughTicketsException();
        }

        booking.setTicketCount(request.getTicketCount());
        event.setAvailableTickets(event.getAvailableTickets() - diff);

        return toDto(booking);
    }

    @Override
    @PreAuthorize("hasRole('USER') and @bookingSecurity.isOwner(#id)")
    @Transactional(readOnly = true)
    public BookingResponseDto getBookingById(Long id) {
        BookingEntity booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        return bookingMapper.toDto(booking);
    }

    @Override
    @PreAuthorize("(hasRole('USER') and @bookingSecurity.isOwner(#id)) or hasRole('ADMIN')")
    public void cancelBooking(Long id) {
        BookingEntity booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        EventEntity event = booking.getEvent();
        event.setAvailableTickets(event.getAvailableTickets() + booking.getTicketCount());
        bookingRepository.delete(booking);
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public PageableBookingResponseDto getAllBookings(Long eventId, Boolean unconfirmedOnly, PageableDto pageable) {

        Pageable pageRequest = PageRequest.of(
                pageable.getPage(),
                pageable.getSize()
        );

        Specification<BookingEntity> spec =
                Specification.where(BookingSpecifications.byEventId(eventId))
                        .and(BookingSpecifications.unconfirmedOnly(unconfirmedOnly));

        Page<BookingEntity> page = bookingRepository.findAll(spec, pageRequest);

        return PageableBookingResponseDto.from(page.map(bookingMapper::toDto));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void confirmBooking(Long id) {
        BookingEntity booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        if (booking.isConfirmed()) {
            throw new BookingAlreadyConfirmedException();
        }

        booking.setConfirmed(true);

        BookingConfirmedNotificationDto dto = new BookingConfirmedNotificationDto(
                booking.getEvent().getTitle(),
                booking.getUser().getTelegramChatId()
        );

        notificationDispatcher.dispatch(
                new NotificationEvent(
                        NotificationType.BOOKING_CONFIRMED, dto));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public void deleteBooking(Long id) {
        BookingEntity booking = bookingRepository.findById(id)
                .orElseThrow(() -> new BookingNotFoundException(id));

        UserEntity user = booking.getUser();
        EventEntity event = booking.getEvent();
        int ticketCount = booking.getTicketCount();

        event.setAvailableTickets(event.getAvailableTickets() + ticketCount);

        bookingRepository.delete(booking);

        BookingCancelledNotificationDto data = new BookingCancelledNotificationDto(
                user.getId(),
                event.getTitle(),
                ticketCount,
                user.getTelegramChatId()
        );
        notificationDispatcher.dispatch(new NotificationEvent(
                NotificationType.BOOKING_CANCELLED,
                data
        ));
    }

    private BookingResponseDto toDto(BookingEntity entity) {
        return bookingMapper.toDto(entity);
    }
}
