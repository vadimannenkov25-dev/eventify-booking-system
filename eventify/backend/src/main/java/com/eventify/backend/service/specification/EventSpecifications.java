package com.eventify.backend.service.specification;

import com.eventify.backend.entity.EventEntity;
import org.springframework.data.jpa.domain.Specification;

import java.time.OffsetDateTime;

public class EventSpecifications {

    public static Specification<EventEntity> after(OffsetDateTime from) {
        return (root, query, cb) ->
                from == null
                        ? cb.conjunction()
                        : cb.greaterThanOrEqualTo(root.get("dateTime"), from);
    }

    public static Specification<EventEntity> before(OffsetDateTime to) {
        return (root, query, cb) ->
        to == null
        ? cb.conjunction()
        : cb.lessThanOrEqualTo(root.get("dateTime"), to);
    }
}
