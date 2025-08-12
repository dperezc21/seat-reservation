package org.test.utils;

public enum MenuReservationOptions {
    ONE(1,"Reserve a Seat"),
    TWO(2, "Cancel Reservation"),
    THREE(3, "Ticket List"),
    FOUR(4, "Show map"),
    ZERO(0, "Go Back");

    private final String value;
    private final int number;

    MenuReservationOptions(int number, String value) {
        this.number = number;
        this.value = value;
    }

    public int getNumber() {
        return number;
    }

    public String getValue() {
        return value;
    }
}
