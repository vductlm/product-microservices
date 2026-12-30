package com.ductlmse.microservices.api.core.event;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.ZonedDateTime;

@Getter
@RequiredArgsConstructor
public class Event<K, T> {

    public enum Type {
        DELETE, CREATE
    }

    private final Type eventType;
    private final K key;
    private final T data;
    private final ZonedDateTime createdAt = ZonedDateTime.now();

    @JsonSerialize(using = ZonedDateTimeSerializer.class)
    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }
}