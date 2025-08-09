package org.test.reservation.exceptions;

public class SeatStateBusyException extends RuntimeException {
    public SeatStateBusyException(String message) {
        super(message);
    }
}
