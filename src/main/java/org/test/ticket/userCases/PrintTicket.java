package org.test.ticket.userCases;

import org.test.PrintFormat;
import org.test.ticket.models.Ticket;

public class PrintTicket implements PrintFormat<Ticket> {

    @Override
    public void print(Ticket data) {
        System.out.println();
        System.out.println("----------//----------");
        System.out.println("Ticket Info");

        System.out.println("chair"+ data.getColumn());
        System.out.println("Row: "+ data.getRow());
        System.out.println("Hour and Date: " + data.getDate());
        System.out.println("----------//----------");
        System.out.println();
    }
}
