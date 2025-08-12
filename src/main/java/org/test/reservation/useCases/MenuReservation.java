package org.test.reservation.useCases;

import org.test.reservation.interfaces.Menu;
import org.test.utils.MenuReservationOptions;

public class MenuReservation implements Menu {

    private void menu() {
        System.out.println("Welcome to the Reservation Menu");
        System.out.println();
        for(MenuReservationOptions menu: MenuReservationOptions.values()) {
            System.out.println(menu.getNumber() +". "+ menu.getValue());
        }
        System.out.print("choice a option: ");
    }

    @Override
    public void show() {
        menu();
    }
}
