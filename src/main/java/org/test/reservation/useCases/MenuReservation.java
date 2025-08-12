package org.test.reservation.useCases;

import org.test.reservation.interfaces.Menu;

public class MenuReservation implements Menu {

    private void menu() {
        System.out.println("Welcome to the Reservation Menu");
        System.out.println();
        System.out.println("1. Reserve a Seat");
        System.out.println("2. Cancel Reservation");
        System.out.println("3. Ticket List");
        System.out.println("4. Show map");
        System.out.println("5. Go Back");
        System.out.print("choice a option: ");
    }

    @Override
    public void show() {
        menu();
    }
}
