package org.test;

import org.test.reservation.Reservation;
import org.test.ticket.Ticket;

import java.util.Scanner;
import java.util.logging.Logger;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private final static Logger logger = Logger.getLogger(Main.class.getName());
    private final static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {

        try {
            LauncherContext launcherContext = null;
            while (true) {
                menu();
                System.out.print("Selected option: ");
                int optionSelected = scanner.nextInt();
                if(optionSelected == 1) launcherContext = new LauncherContext(new Reservation());
                else if (optionSelected == 2) launcherContext = new LauncherContext(new Ticket());
                else if (optionSelected == 3) break;
                assert launcherContext != null;
                launcherContext.launcher().run();
                System.out.println();
            }

        } catch (Exception e) {
            logger.info(e.getMessage());
        }
    }

    public static void menu() {
        System.out.println("Welcome to main menu");
        System.out.println();
        System.out.println("1. Reservation Menu");
        System.out.println("2. ticket Menu");
        System.out.println("3. finish");
    }
}