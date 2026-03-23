package com.saloon.model;

public class Appointment {
    private String customerName;
    private String service;
    private String date;
    private String time;

    public Appointment(String customerName, String service, String date, String time) {
        this.customerName = customerName;
        this.service = service;
        this.date = date;
        this.time = time;
    }

    public String getCustomerName() { return customerName; }
    public String getService()      { return service; }
    public String getDate()         { return date; }
    public String getTime()         { return time; }

    @Override
    public String toString() {
        return "Appointment[" + customerName + " | " + service + " | " + date + " @ " + time + "]";
    }
}
