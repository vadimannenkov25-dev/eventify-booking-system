package com.eventify.backend.service.specification;

import com.eventify.backend.entity.BookingEntity;
import org.springframework.data.jpa.domain.Specification;

public class BookingSpecifications {

    public static Specification<BookingEntity> byEventId(Long eventId) {
        return (root, query, cb) ->
                eventId == null
                        ? cb.conjunction()
                        : cb.equal(root.get("event").get("id"), eventId);
    }

    public static Specification<BookingEntity> unconfirmedOnly(Boolean unconfirmed) {
        return (root, query, cb) ->
                Boolean.TRUE.equals(unconfirmed)
                        ? cb.isFalse(root.get("confirmed"))
                        : cb.conjunction();


    }
}
