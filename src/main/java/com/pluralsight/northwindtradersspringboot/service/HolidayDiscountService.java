package com.pluralsight.northwindtradersspringboot.service;

import org.springframework.stereotype.Service;

@Service
public class HolidayDiscountService implements DiscountService {
    @Override
    public String getName () {
        return "Holiday";
    }

    @Override
    public double getPercentage () {
        return 25.0;
    }
}
