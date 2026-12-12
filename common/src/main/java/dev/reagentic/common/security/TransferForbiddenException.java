package dev.reagentic.common.security;


public class TransferForbiddenException extends RuntimeException {
    public TransferForbiddenException(String message) {
        super(message);
    }
}