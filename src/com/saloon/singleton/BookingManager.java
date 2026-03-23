package com.saloon.singleton;

import com.saloon.model.Appointment;
import com.saloon.observer.AppointmentObserver;
import com.saloon.observer.AppointmentSubject;

import java.util.ArrayList;
import java.util.List;

public class BookingManager implements AppointmentSubject {

    // Singleton instance
    private static BookingManager instance;

    private final List<AppointmentObserver> observers = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();

    // Private constructor - prevents external instantiation
    private BookingManager() {}


    // Returns the single instance of BookingManager.

    public static BookingManager getInstance() {
        if (instance == null) {
            instance = new BookingManager();
        }
        return instance;
    }

    // Books an appointment and notifies all registered observers.

    public void bookAppointment(Appointment appointment) {
        appointments.add(appointment);
        System.out.println("\n[SYSTEM] Appointment booked: " + appointment);
        notifyBooking(appointment);
    }

    
    // Cancels an appointment and notifies all registered observers.

    public void cancelAppointment(Appointment appointment) {
        appointments.remove(appointment);
        System.out.println("\n[SYSTEM] Appointment cancelled: " + appointment);
        notifyCancellation(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointments;
    }

    // --- AppointmentSubject implementation ---

    @Override
    public void registerObserver(AppointmentObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(AppointmentObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyBooking(Appointment appointment) {
        for (AppointmentObserver obs : observers) {
            obs.onAppointmentBooked(appointment);
        }
    }

    @Override
    public void notifyCancellation(Appointment appointment) {
        for (AppointmentObserver obs : observers) {
            obs.onAppointmentCancelled(appointment);
        }
    }
}
