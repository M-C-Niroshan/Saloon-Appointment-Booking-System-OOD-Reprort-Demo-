package com.saloon.observer;

import com.saloon.model.Appointment;

public interface AppointmentObserver {
    void onAppointmentBooked(Appointment appointment);
    void onAppointmentCancelled(Appointment appointment);
}
