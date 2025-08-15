package org.test.ticket.userCases;

import org.test.client.useCases.RequestClientInfo;
import org.test.reservation.exceptions.SeatReservedException;
import org.test.reservation.models.Seat;
import org.test.reservation.useCases.SeatReservation;
import org.test.ticket.models.Ticket;
import org.test.utils.ColorTextFormat;
import org.test.utils.PrintFormat;
import org.test.utils.ThreadSleep;

import java.util.Date;

public class GenerateTicket {

    private final PrintFormat<Ticket> printFormat = new PrintTicket();
    private final TicketList ticketList = new TicketList();

    public GenerateTicket() {}

    public void generate() {
        try {
            Ticket ticket = new Ticket();
            Seat seatSelect = SeatReservation.getSeatReserved();
            if (seatSelect == null) throw new SeatReservedException("Seat Null: Error to generate ticket of seat reserved");
            ticket.setDate(new Date());
            ticket.setColumn(this.getColumnOfSeat(seatSelect.getIdentifier()));
            ticket.setRow(this.getRowOfSeat(seatSelect.getIdentifier()));
            ticket.setClient(RequestClientInfo.getInfoClient());
            ticketList.addTicket(ticket);
            printFormat.print(ticket);
            ThreadSleep.sleep(3);
        } catch (SeatReservedException e) {
            System.out.println(ColorTextFormat.redColor(e.getMessage()));
        }

    }

    private String getColumnOfSeat(String code) {
        return code.substring(0, 1);
    }

    private String getRowOfSeat(String code) {
        return code.substring(1);
    }
}
