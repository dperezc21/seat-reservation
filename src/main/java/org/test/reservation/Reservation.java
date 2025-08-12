package org.test.reservation;

import org.test.reservation.exceptions.SeatReservedException;
import org.test.reservation.interfaces.Menu;
import org.test.reservation.models.Seat;
import org.test.reservation.models.SeatState;
import org.test.reservation.useCases.*;
import org.test.ticket.models.Ticket;
import org.test.ticket.userCases.GenerateTicket;
import org.test.ticket.userCases.PrintTicketList;
import org.test.ticket.userCases.TicketList;
import org.test.utils.ColorTextFormat;
import org.test.utils.MenuReservationOptions;
import org.test.utils.ScannerSingleton;

import java.util.List;
import java.util.Scanner;

public class Reservation {
    private final Scanner scanner = ScannerSingleton.getInstance().getScanner();
    private final Menu menuReservation = new MenuReservation();
    private final SeatReservation reservation = new SeatReservation();
    private final CancelReservation cancelReservation = new CancelReservation();
    private final PrintTicketList printTicketList = new PrintTicketList();
    private String[][] matrix;

    public Reservation() {
        int numberColumns = 10;
        int numberRows = 10;
        this.matrix = SeatMatrixMap.buildInitialSeatMatrix(SeatState.FREE.getState(), numberRows, numberColumns);
        SeatsList.buildSeatsReservation(SeatState.FREE, numberRows, numberColumns);
    }

    public void reserve() throws SeatReservedException {
        System.out.println();
        menuReservation.show();
        GenerateTicket generateTicket = new GenerateTicket();
        int optionSelected = scanner.nextInt();
        while (optionSelected != MenuReservationOptions.ZERO.getNumber()) {
            if(optionSelected == MenuReservationOptions.ONE.getNumber()) {
                this.optionReserve();
                generateTicket.generate();
            }
            if(optionSelected == MenuReservationOptions.TWO.getNumber()) this.optionCancelReserve();
            if(optionSelected == MenuReservationOptions.THREE.getNumber()) this.showTicketList();
            if(optionSelected == MenuReservationOptions.FOUR.getNumber()) PrintSeatsMap.print(matrix);
            menuReservation.show();
            optionSelected = scanner.nextInt();
            System.out.println();
        }
    }

    public String receiveCode() {
        System.out.print("typing the seat code: ");
        return scanner.next();
    }

    public void optionReserve() {
        reservation.reserve(receiveCode());
        this.setNewMatrix(SeatsList.getSeats());
    }

    public void optionCancelReserve() {
        cancelReservation.cancelSeatReservation(receiveCode());
        this.setNewMatrix(SeatsList.getSeats());
    }

    public void setNewMatrix(Seat[][] matrix) {
        this.matrix = SeatMatrixMap.buildSeatMatrix(matrix);
    }

    private void showTicketList() {
        List<Ticket> list = TicketList.getTicketList();
        if(list.isEmpty()) System.out.println(ColorTextFormat.redColor("Ticket List Empty"));
        else this.printTicketList.printTickets(list);
    }
}
