package com.saloon.decorator;

public class HeadMassageDecorator extends ServiceDecorator {

    public HeadMassageDecorator(SaloonService service) {
        super(service);
    }

    @Override
    public String getDescription() {
        return wrappedService.getDescription() + " + Head Massage";
    }

    @Override
    public double getPrice() {
        return wrappedService.getPrice() + 750.00;
    }
}
