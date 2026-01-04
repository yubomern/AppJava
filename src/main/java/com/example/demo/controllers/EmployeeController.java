package com.example.demo.controllers;

import com.example.demo.models.Employee;
import com.example.demo.repository.EmpolyeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class EmployeeController {

    @Autowired
    private EmpolyeeRepository empolyeeRepository ;

    @GetMapping("/index")
    public String showIndexPage (Model model){
        model.addAttribute("employees",  empolyeeRepository.findAll());


        return  "index";

    }

    @GetMapping("/edit/{id}")

    public String editEmployee  (@PathVariable("id") Long id , Model  model){

        Employee emploee  =  empolyeeRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("invalid perosn  id " + id)) ;

        model.addAttribute("employee" ,emploee) ;

        return "edit-employee";
    }

    @GetMapping("/add-employee")
    public String saveEmployee (Employee employee, Model modal){

        modal.addAttribute("employee" ,  empolyeeRepository.save(employee)) ;

        return  "redirect:/index";
    }

    @GetMapping("/delete/{id}")
    public  String deleteEmployee (@PathVariable("id") Long id ,  Model model){

        Employee  person =   empolyeeRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("PERSON ID NOT FOUD " + id)) ;



        empolyeeRepository.deleteById(id);
        return "redirect:/index";
    }
}
