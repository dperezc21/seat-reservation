package org.test.ticket.userCases;

import org.test.utils.PrintFormat;
import org.test.repositories.SeatRepository;
import org.test.reservation.exceptions.SeatReservedException;
import org.test.reservation.models.Seat;
import org.test.reservation.useCases.SeatReservation;
import org.test.ticket.models.Ticket;

import java.util.Date;

public class GenerateTicket implements SeatRepository {

    private final Ticket ticket = new Ticket();
    private final PrintFormat<Ticket> printFormat = new PrintTicket();

    public GenerateTicket() {}

    public void generate() throws SeatReservedException {
        Seat seatSelect = SeatReservation.getSeatReserved();
        if (seatSelect == null) throw new SeatReservedException("seat Null: Error to generate ticket of seat reserved");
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
        try {
            this.generate();
        } catch (SeatReservedException e) {
            System.out.println(e.getMessage());
        }
    }
}
