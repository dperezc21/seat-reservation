package org.test.ticket.models;

import org.test.client.models.Client;

import java.util.Date;

public class Ticket {
    private String column;
    private String row;
    private Date date;
    private Client client;

    public Ticket() {}

    public String getColumn() {
        return column;
    }

    public void setColumn(String column) {
        this.column = column;
    }

    public String getRow() {
        return row;
    }

    public void setRow(String row) {
        this.row = row;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "column='" + column + '\'' +
                ", row='" + row + '\'' +
                ", date=" + date +
                '}';
    }
}
