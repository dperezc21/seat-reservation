package org.test.ticket.userCases;

import org.test.ticket.models.Ticket;

import java.util.ArrayList;
import java.util.List;

public class TicketList {

    private static final List<Ticket> ticketList = new ArrayList<>();

    public void addTicket(Ticket ticket) {
        ticketList.add(ticket);
    }

    public static List<Ticket> getTicketList() {
        return ticketList;
    }
}
