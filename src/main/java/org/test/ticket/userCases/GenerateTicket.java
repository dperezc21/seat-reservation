package org.test.ticket.userCases;

import org.test.PrintFormat;
import org.test.repositories.SeatRepository;
import org.test.reservation.models.Seat;
import org.test.reservation.useCases.SeatReservation;
import org.test.ticket.models.Ticket;

import java.util.Date;

public class GenerateTicket implements SeatRepository {

    private final Ticket ticket = new Ticket();
    private final PrintFormat<Ticket> printFormat = new PrintTicket();

    public GenerateTicket() {}

    public void generate() {
        Seat seatSelect = SeatReservation.getSeatReserved();
        this.ticket.setDate(new Date());
        this.ticket.setColumn(this.getColumnOfSeat(seatSelect.getIdentifier()));
        this.ticket.setRow(this.getRowOfSeat(seatSelect.getIdentifier()));
        printFormat.print(this.ticket);
    }

    private String getColumnOfSeat(String code) {
        return code.substring(0, 1);
    }

    private String getRowOfSeat(String code) {
        return code.substring(1);
    }

    @Override
    public void run() {
        this.generate();
    }
}
