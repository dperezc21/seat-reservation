package org.test.reservation.useCases;

import org.test.reservation.exceptions.SeatStateBusyException;
import org.test.reservation.models.Seat;
import org.test.reservation.models.SeatState;
import org.test.utils.ColorTextFormat;

public class SeatReservation {

    private static Seat seatReserved;

    public void reserve(String code) {
        try {
            seatReserved = null;
            Seat[][] matrix = SeatsList.getSeats();
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[i].length; j++) {
                    Seat seatCurrent = matrix[i][j];
                    if(seatCurrent.getState().equals(SeatState.OCCUPIED) && seatCurrent.getIdentifier().equals(code))
                        throw new SeatStateBusyException("seat busy, choice other seat");
                    if(seatCurrent.getIdentifier().equals(code)) {
                        SeatsList.getSeats()[i][j].setState(SeatState.OCCUPIED);
                        seatReserved = SeatsList.getSeats()[i][j];
                        break;
                    }
                }
            }
        } catch (SeatStateBusyException e) {
            System.out.println(ColorTextFormat.redColor(e.getMessage()));
        }
    }

    public static Seat getSeatReserved() {
        return seatReserved;
    }
}
