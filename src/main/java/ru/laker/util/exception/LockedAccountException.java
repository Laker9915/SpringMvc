package ru.laker.util.exception;

public class LockedAccountException extends RuntimeException {

    public LockedAccountException(String username) {
        super("Account is locked for username: " + username);
    }
}
