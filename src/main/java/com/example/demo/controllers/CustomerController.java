package com.example.demo.controllers;


import com.example.demo.models.Customer;
import com.example.demo.service.CustomerService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/customers")
@RequiredArgsConstructor

public class CustomerController {
    private final CustomerService customerService;


    @GetMapping("/")
    public String viewHomePage(Model model) {

        // call the service to retrieve all customers
        final List<Customer> customerList = customerService.getAllCustomers();

        // once the customers are retrieved, you can
        // store them in model and return the view
        model.addAttribute("customerList", customerList);

        return "customers";
    }

}
