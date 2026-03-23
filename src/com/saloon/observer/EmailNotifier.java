package com.saloon.observer;

import com.saloon.model.Appointment;

public class EmailNotifier implements AppointmentObserver {

    @Override
    public void onAppointmentBooked(Appointment appointment) {
        System.out.println("[EMAIL] To: " + appointment.getCustomerName()
                + " | Subject: Appointment Confirmed"
                + " | Service: " + appointment.getService()
                + " | Date: " + appointment.getDate()
                + " | Time: " + appointment.getTime());
    }

    @Override
    public void onAppointmentCancelled(Appointment appointment) {
        System.out.println("[EMAIL] To: " + appointment.getCustomerName()
                + " | Subject: Appointment Cancelled"
                + " | Service: " + appointment.getService()
                + " on " + appointment.getDate() + " has been cancelled.");
    }
}
