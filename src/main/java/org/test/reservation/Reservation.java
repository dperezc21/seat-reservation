package org.test.reservation;

import org.test.utils.ScannerSingleton;
import org.test.utils.SeatStrategyContext;
import org.test.repositories.SeatRepository;
import org.test.reservation.interfaces.Menu;
import org.test.reservation.models.Seat;
import org.test.reservation.models.SeatState;
import org.test.reservation.useCases.*;
import org.test.ticket.userCases.GenerateTicket;

import java.util.Scanner;

public class Reservation implements SeatRepository {
    private final Scanner scanner = ScannerSingleton.getInstance().getScanner();
    private final Menu menuReservation = new MenuReservation();
    private final SeatReservation reservation = new SeatReservation();
    private final CancelReservation cancelReservation = new CancelReservation();
    private String[][] matrix;

    public Reservation() {
        int numberColumns = 10;
        int numberRows = 10;
        this.matrix = SeatMatrixMap.buildInitialSeatMatrix(SeatState.FREE.getState(), numberRows, numberColumns);
        SeatsList.buildSeatsReservation(SeatState.FREE, numberRows, numberColumns);
    }

    @Override
    public void run() {
        System.out.println();
        menuReservation.show();
        SeatRepository generateTicket = new SeatStrategyContext(new GenerateTicket()).seatRepository();
        int optionSelected = scanner.nextInt();
        while (optionSelected != 4) {
            if(optionSelected == 1) {
                this.optionReserve();
                generateTicket.run();
            }
            if(optionSelected == 2) this.optionCancelReserve();
            if(optionSelected == 3) PrintSeatsMap.print(matrix);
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
}
