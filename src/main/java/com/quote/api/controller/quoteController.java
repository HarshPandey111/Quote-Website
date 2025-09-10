package com.quote.api.controller;

import com.quote.api.service.quoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/api")
public class quoteController {
    @Autowired
   private  quoteService quote;
    @GetMapping("/quote")
    public String fun(){
        return quote.run();
    }
    @GetMapping("/quote1")
    public String gun(){
        return "index";
    }
}
