package ru.laker.util.exception;

import tools.jackson.core.JacksonException;

public class JsonProcessingException extends JacksonException {
    protected JsonProcessingException(String msg) {
        super(msg);
    }
}
