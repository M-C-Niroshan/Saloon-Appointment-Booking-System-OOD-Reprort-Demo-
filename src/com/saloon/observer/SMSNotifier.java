package com.saloon.observer;

import com.saloon.model.Appointment;

public class SMSNotifier implements AppointmentObserver {

    @Override
    public void onAppointmentBooked(Appointment appointment) {
        System.out.println("[SMS] Dear " + appointment.getCustomerName()
                + ", your appointment for '" + appointment.getService()
                + "' is confirmed on " + appointment.getDate()
                + " at " + appointment.getTime() + ".");
    }

    @Override
    public void onAppointmentCancelled(Appointment appointment) {
        System.out.println("[SMS] Dear " + appointment.getCustomerName()
                + ", your appointment for '" + appointment.getService()
                + "' on " + appointment.getDate() + " has been cancelled.");
    }
}
