package com.saloon;

import com.saloon.decorator.*;
import com.saloon.model.Appointment;
import com.saloon.observer.EmailNotifier;
import com.saloon.observer.SMSNotifier;
import com.saloon.singleton.BookingManager;


//Main entry point for the Saloon Appointment Booking System.

public class Main {

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("   Saloon Appointment Booking System");
        System.out.println("==============================================\n");

        // PATTERN 1: SINGLETON
        // BookingManager.getInstance() always returns the same object.

        BookingManager manager = BookingManager.getInstance();
        BookingManager managerRef2 = BookingManager.getInstance();
        System.out.println("--- Singleton Pattern Demo ---");
        System.out.println("Same instance? " + (manager == managerRef2)); // true

        // PATTERN 2: OBSERVER
        // Register observers; they will be notified on every booking/cancellation.

        System.out.println("\n--- Observer Pattern: Registering Notifiers ---");
        SMSNotifier   sms   = new SMSNotifier();
        EmailNotifier email = new EmailNotifier();
        manager.registerObserver(sms);
        manager.registerObserver(email);

        // PATTERN 3: DECORATOR

        System.out.println("\n--- Decorator Pattern: Building Services ---");

        // Customer 1: Basic haircut only
        SaloonService service1 = new BasicHaircut();
        System.out.println("Service: " + service1.getDescription()
                + " | Price: LKR " + service1.getPrice());

        // Customer 2: Haircut + Hair Colouring
        SaloonService service2 = new HairColoringDecorator(new BasicHaircut());
        System.out.println("Service: " + service2.getDescription()
                + " | Price: LKR " + service2.getPrice());

        // Customer 3: Haircut + Hair Colouring + Head Massage
        SaloonService service3 = new HeadMassageDecorator(
                                    new HairColoringDecorator(new BasicHaircut()));
        System.out.println("Service: " + service3.getDescription()
                + " | Price: LKR " + service3.getPrice());

        // Booking appointments (triggers Observer notifications)

        System.out.println("\n--- Booking Appointments ---");

        Appointment appt1 = new Appointment("Nimal Perera",  service1.getDescription(), "2026-03-25", "10:00 AM");
        Appointment appt2 = new Appointment("Kamali Silva",  service2.getDescription(), "2026-03-25", "11:00 AM");
        Appointment appt3 = new Appointment("Ruwan Fernando", service3.getDescription(), "2026-03-26", "02:00 PM");

        manager.bookAppointment(appt1);
        manager.bookAppointment(appt2);
        manager.bookAppointment(appt3);

        // Cancelling an appointment (triggers Observer notifications)

        System.out.println("\n--- Cancelling an Appointment ---");
        manager.cancelAppointment(appt2);

        // Display remaining appointments

        System.out.println("\n--- All Current Appointments ---");
        if (manager.getAllAppointments().isEmpty()) {
            System.out.println("No appointments scheduled.");
        } else {
            manager.getAllAppointments().forEach(a -> System.out.println("  " + a));
        }

        System.out.println("\n==============================================");
        System.out.println("   End of Demonstration");
        System.out.println("==============================================");
    }
}
