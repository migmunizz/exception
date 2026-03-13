package enitites;

import exceptions.DateInvalid;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;

public class Reservation {
    private Integer roomNumber;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Reservation(Integer roomNumber, LocalDate checkIn, LocalDate checkOut) throws DateInvalid, InputMismatchException {
        this.roomNumber = roomNumber;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        if (checkOut.isBefore(checkIn)) {

            throw new DateInvalid("Erro: check-out deve ser depois do check-in");

        }
        }
        public long duration () {
            return ChronoUnit.DAYS.between(checkIn, checkOut);
        }
        public void updateDates (LocalDate checkIn, LocalDate checkOut) throws DateInvalid {
            LocalDate now = LocalDate.now();
            this.checkIn = checkIn;
            this.checkOut = checkOut;
            if (checkIn.isBefore(now) || checkOut.isBefore(now)) {
                throw new DateInvalid("Erro: datas de reserva devem ser futuras");
            }
            if (checkOut.isBefore(checkIn)) {
                throw new DateInvalid("Erro: check-out deve ser depois do check-in");


            }

        }
        @Override
        public String toString () {
            return "Room " +
                    roomNumber +
                    ", Check-in: " +
                    checkIn +
                    ",, Check-out: " +
                    checkOut +
                    ", " +
                    duration() +
                    " nights";
        }
        public Integer getRoomNumber () {
            return roomNumber;
        }

        public void setRoomNumber (Integer roomNumber){
            this.roomNumber = roomNumber;
        }

        public LocalDate getCheckIn () {
            return checkIn;
        }


        public LocalDate getCheckOut () {
            return checkOut;
        }

}
