package com.quote.api.service;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
@Component
public class quoteService {

    private List<String> list = new ArrayList<>();

    // Constructor to initialize the list of quotes
    public quoteService() {
        list.add("The only way to do great work is to love what you do.");
        list.add("Success is not final, failure is not fatal: It is the courage to continue that counts.");
        list.add("Don’t watch the clock; do what it does. Keep going.");
        list.add("It is never too late to be what you might have been.");
        list.add("Try again");
    }
    public String run(){
        int randomNumber = (int) (Math.random() * 5);
         return list.get(randomNumber);
    }
}
