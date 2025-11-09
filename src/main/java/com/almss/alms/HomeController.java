package com.almss.alms;
import com.almss.alms.Repository.realuRepository;
import com.almss.alms.entities.realu;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;

import java.time.LocalDate;

@Controller
public class HomeController {
    @GetMapping("/home")
    public String homep(){
        return "komeP";
    }
    @GetMapping("/LM")
    public String lear(){
        return "LearnMore";
    }
//    @GetMapping("/RG")
//    public String hop(){
//        return "Reg";
//    }
//    @GetMapping("/lg")
//    public String hmp(){
//        return "Iog";
//    }
    @GetMapping("/routes/domestic")
    public String hnp(){
        return "dom";
    }
    @GetMapping("/routes/international")
    public String hep(){
        return "int";
    }

    @GetMapping("/routes/domestic/sylhet")
    public String sylt(){
        return "sylhet";
    }
    @GetMapping("/routes/domestic/dhaka")
    public String dha(){
        return "dhaka";
    }
    @GetMapping("/routes/domestic/chittagong")
    public String chatt(){
        return "chittagong";
    }
    @GetMapping("/routes/domestic/coxsbazar")
    public String cox(){return "coxsbazar";}
    @GetMapping("/routes/domestic/jessore")
    public String jess(){return "jessore";}
//    @GetMapping("/routes/domestic/singapore")
//    public String sin(){
//        return "singapore";
//    }
//    @GetMapping("/routes/domestic/london")
//    public String lon(){
//        return "london";
//    }
//    @GetMapping("/routes/domestic/bangkok")
//    public String ban(){return "bangkok";}
//    @GetMapping("/routes/domestic/newyork")
//    public String york(){return "newyork";}
//
//    @GetMapping("/routes/domestic/dubai")
//    public String dub(){return "dubai";}
    @GetMapping("/routes/international/singapore")
    public String sin(){
        return "singapore";
    }
    @GetMapping("/routes/international/london")
    public String lon(){
        return "london";
    }
    @GetMapping("/routes/international/bangkok")
    public String ban(){return "bangkok";}
    @GetMapping("/routes/international/newyork")
    public String york(){return "newyork";}

    @GetMapping("/routes/international/dubai")
    public String dub(){return "dubai";}

    @Autowired
    private realuRepository realuRepository;

    @GetMapping("/RG")
    public String showRegisterPage(Model model) {
        model.addAttribute("realu", new realu());
        return "Reg"; // ✅ refers to Reg.html in templates
    }


    @PostMapping("/RG")
    public String registerUser(@ModelAttribute realu realu, Model model) {
        realuRepository.save(realu);
        model.addAttribute("message", "Registration successful!");
        return "Reg"; // reload the same page with success message
    }

    @PostMapping("/searchFlights")
    public String searchFlights(@RequestParam LocalDate departDate,
                                @RequestParam(required = false) LocalDate returnDate,
                                Model model) {

        LocalDate today = LocalDate.now();

        if (departDate.isBefore(today)) {
            model.addAttribute("error", "Departure date cannot be in the past!");
            return "komeP";
        }

        if (returnDate != null && returnDate.isBefore(departDate)) {
            model.addAttribute("error", "Return date cannot be before departure date!");
            return "komeP";
        }

        model.addAttribute("message", "Searching flights...");
        return "results"; // your results page
    }


}
