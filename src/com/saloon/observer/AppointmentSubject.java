package com.saloon.observer;

import com.saloon.model.Appointment;

public interface AppointmentSubject {
    void registerObserver(AppointmentObserver observer);
    void removeObserver(AppointmentObserver observer);
    void notifyBooking(Appointment appointment);
    void notifyCancellation(Appointment appointment);
}
