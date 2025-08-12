package org.test;

import org.test.reservation.Reservation;
import org.test.utils.SeatStrategyContext;

import java.util.logging.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private final static Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        try {
            SeatStrategyContext seatStrategyContext = new SeatStrategyContext(new Reservation());
            seatStrategyContext.seatRepository().run();

        } catch (Exception e) {
            logger.info(e.getMessage());
        }
    }
}