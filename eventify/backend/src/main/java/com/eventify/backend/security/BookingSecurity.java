package com.eventify.backend.security;

import com.eventify.backend.repository.BookingRepository;
import com.eventify.backend.security.currentuser.CurrentUser;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("bookingSecurity")
@RequiredArgsConstructor
public class BookingSecurity {

    private final BookingRepository bookingRepository;
    private final CurrentUser currentUser;

    public boolean isOwner(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .map(b -> b.getUser().getId().equals(currentUser.getId()))
                .orElse(false);
    }
}
