package com.eventify.backend.service.impl;

import com.eventify.backend.dto.event.EventCreateRequestDto;
import com.eventify.backend.dto.event.EventResponseDto;
import com.eventify.backend.dto.event.EventUpdateRequestDto;
import com.eventify.backend.dto.event.PageableEventResponseDto;
import com.eventify.backend.dto.notification.NotificationEvent;
import com.eventify.backend.dto.other.NotificationType;
import com.eventify.backend.dto.pageable.PageableDto;
import com.eventify.backend.entity.EventEntity;
import com.eventify.backend.handler.exception.event.EventNotFoundException;
import com.eventify.backend.handler.exception.event.InvalidDateRangeException;
import com.eventify.backend.mapper.EventMapper;
import com.eventify.backend.notification.NotificationDispatcher;
import com.eventify.backend.repository.EventRepository;
import com.eventify.backend.service.EventService;
import com.eventify.backend.service.specification.EventSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class EventServiceImpl implements EventService {

    private final NotificationDispatcher notificationDispatcher;
    private final EventRepository eventRepository;
    private final EventMapper eventMapper;

    @Override
    @Transactional(readOnly = true)
    public PageableEventResponseDto getEvents(OffsetDateTime from, OffsetDateTime to, PageableDto pageable) {
        if (pageable.getPage() == null) {
            pageable.setPage(0);
        }
        if (pageable.getSize() == null) {
            pageable.setSize(10);
        }

        Pageable pageRequest = PageRequest.of(
                pageable.getPage(),
                pageable.getSize()
        );
        if (from != null && to != null && from.isAfter(to)) {
            throw new InvalidDateRangeException();
        }
        Specification<EventEntity> spec = Specification.where(EventSpecifications.after(from))
                .and(EventSpecifications.before(to));

        Page<EventEntity> page =
                eventRepository.findAll(spec, pageRequest);
        return PageableEventResponseDto.from(page.map(eventMapper::toDto));
    }

    @Override
    @Transactional(readOnly = true)
    public EventResponseDto getEventById(Long id) {

        EventEntity event = eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));

        return eventMapper.toDto(event);
    }

    @Override
    public EventResponseDto createEvent(EventCreateRequestDto request) {
        EventEntity event = eventMapper.fromCreate(request);

        EventEntity savedEvent = eventRepository.save(event);

        notificationDispatcher.dispatch(
                new NotificationEvent(
                        NotificationType.NEW_EVENT,
                        savedEvent.getId()
                )
        );

        return eventMapper.toDto(savedEvent);
    }

    @Override
    public EventResponseDto updateEvent(Long id, EventUpdateRequestDto request) {
        EventEntity event = eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));

        eventMapper.update(event, request);
        return eventMapper.toDto(event);
    }

    @Override
    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new EventNotFoundException(id);
        }
        eventRepository.deleteById(id);
    }
}
