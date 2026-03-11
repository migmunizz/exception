package aplication;

import enitites.Reservation;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {
        Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");



        System.out.println("Room number: ");
        int room = entrada.nextInt();
        entrada.nextLine();
        System.out.println("Check-in date (DD/MM/YYYY): ");
        String checkIn = entrada.nextLine();
        LocalDate dtIn = LocalDate.parse(checkIn,fmt);
        System.out.println("Check-out date (DD/MM/YYYY): ");
        String checkOut = entrada.nextLine();
        LocalDate dtOut = LocalDate.parse(checkOut,fmt);

        if (dtOut.isBefore(dtIn)){
            System.out.println("Erro a data de check-out não pode ser antes do check-in");
        }else {
            Reservation reservation = new Reservation(room,dtIn,dtOut);
            System.out.println("Reservation: "+reservation);

            System.out.println("Enter data  to update the reservation: ");
            System.out.println("Check-in date (DD/MM/YYYY): ");
            checkIn = entrada.nextLine();
            dtIn = LocalDate.parse(checkIn,fmt);
            System.out.println("Check-out date (DD/MM/YYYY): ");
            checkOut = entrada.nextLine();
            dtOut = LocalDate.parse(checkOut,fmt);

            LocalDate now = LocalDate.now();
            if (dtIn.isBefore(now) || dtOut.isBefore(now)){
                System.out.println("Error in date reservation");
            }else if (dtOut.isBefore(dtIn)){
                System.out.println("Error in date reservation");
            }else {
                reservation.updateDates(dtOut,dtIn);
                System.out.println("Reservation: "+reservation);}


        }


    }}
