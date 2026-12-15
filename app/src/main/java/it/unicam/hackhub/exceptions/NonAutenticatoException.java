package it.unicam.hackhub.exceptions;

public class NonAutenticatoException extends RuntimeException {
    public NonAutenticatoException(String message) {
        super(message);
    }
}
