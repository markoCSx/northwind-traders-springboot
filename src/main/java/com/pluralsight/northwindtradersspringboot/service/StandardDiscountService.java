package com.pluralsight.northwindtradersspringboot.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class StandardDiscountService implements DiscountService{
    @Override
    public String getName () {
        return "Standard";
    }

    @Override
    public double getPercentage () {
        return 5.0;
    }
}
