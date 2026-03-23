package com.saloon.decorator;

public abstract class ServiceDecorator implements SaloonService {

    protected SaloonService wrappedService;

    public ServiceDecorator(SaloonService service) {
        this.wrappedService = service;
    }

    @Override
    public String getDescription() {
        return wrappedService.getDescription();
    }

    @Override
    public double getPrice() {
        return wrappedService.getPrice();
    }
}
