package aplication;

import exceptions.DateInvalid;
import enitites.Reservation;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in).useLocale(Locale.US);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        int room = 0;
        boolean valido = false;

        while (!valido) {
            try {
                System.out.print("Room number: ");
                room = entrada.nextInt();
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Erro: digite um número.");
                entrada.nextLine();
            }
        }
try {



    System.out.println("Check-in date (DD/MM/YYYY): ");
    String checkIn = entrada.nextLine();
    LocalDate dtIn = LocalDate.parse(checkIn, fmt);
    System.out.println("Check-out date (DD/MM/YYYY): ");
    String checkOut = entrada.nextLine();
    LocalDate dtOut = LocalDate.parse(checkOut, fmt);


        Reservation reservation = new Reservation(room, dtIn, dtOut);
        System.out.println("Reservation: " + reservation);

        System.out.println("Enter data  to update the reservation: ");
        System.out.println("Check-in date (DD/MM/YYYY): ");
        checkIn = entrada.nextLine();
        dtIn = LocalDate.parse(checkIn, fmt);
        System.out.println("Check-out date (DD/MM/YYYY): ");
        checkOut = entrada.nextLine();
        dtOut = LocalDate.parse(checkOut, fmt);


            reservation.updateDates(dtOut, dtIn);
            System.out.println("Reservation: " + reservation);





} catch (Exception e) {
    System.out.println(e.getMessage());
}

    }}
