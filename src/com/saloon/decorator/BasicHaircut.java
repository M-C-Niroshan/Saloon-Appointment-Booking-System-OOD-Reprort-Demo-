package com.saloon.decorator;

public class BasicHaircut implements SaloonService {

    @Override
    public String getDescription() {
        return "Basic Haircut";
    }

    @Override
    public double getPrice() {
        return 500.00;
    }
}
