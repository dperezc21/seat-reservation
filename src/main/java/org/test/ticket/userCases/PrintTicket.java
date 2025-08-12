package org.test.ticket.userCases;

import org.test.utils.ColorTextFormat;
import org.test.utils.DateFormating;
import org.test.utils.PrintFormat;
import org.test.ticket.models.Ticket;

public class PrintTicket implements PrintFormat<Ticket> {

    @Override
    public void print(Ticket data) {
        System.out.println();
        System.out.println(ColorTextFormat.redColor("----------//----------"));
        System.out.println(ColorTextFormat.greenColor("Ticket Info"));

        System.out.println("Row: "+ data.getRow());
        System.out.println("chair:  "+ data.getColumn());
        System.out.println("Hour and Date: " + DateFormating.dateFormat("dd/MM/yyyy HH:mm:s",data.getDate()));
        System.out.println(ColorTextFormat.redColor("----------//----------"));
        System.out.println();
    }
}
