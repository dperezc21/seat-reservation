package org.test.ticket.models;

import java.util.Date;

public class Ticket {
    private String column;
    private String row;
    private Date date;

    public Ticket() {}

    public Ticket(String column, String row, Date date) {
        this.column = column;
        this.row = row;
        this.date = date;
    }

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

    @Override
    public String toString() {
        return "Ticket{" +
                "column='" + column + '\'' +
                ", row='" + row + '\'' +
                ", date=" + date +
                '}';
    }
}
