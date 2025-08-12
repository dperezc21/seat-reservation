package org.test.ticket.userCases;

import org.test.ticket.models.Ticket;
import org.test.utils.ColorTextFormat;

import java.util.List;

public class PrintTicketList extends PrintTicket {

    public void printTickets(List<Ticket> ticketList) {
        System.out.println(ColorTextFormat.greenColor("TICKET LIST"));
        System.out.println();
        for (Ticket ticket : ticketList) {
            super.print(ticket);
        }
    }
}
