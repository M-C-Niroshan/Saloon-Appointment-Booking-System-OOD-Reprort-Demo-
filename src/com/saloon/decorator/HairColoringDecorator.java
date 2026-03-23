package com.saloon.decorator;

public class HairColoringDecorator extends ServiceDecorator {

    public HairColoringDecorator(SaloonService service) {
        super(service);
    }

    @Override
    public String getDescription() {
        return wrappedService.getDescription() + " + Hair Colouring";
    }

    @Override
    public double getPrice() {
        return wrappedService.getPrice() + 1500.00;
    }
}
