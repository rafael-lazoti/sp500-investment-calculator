package com.smp500calc.smp500calculator;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculatorController {

    @GetMapping("/calculate")
    public Map<String, Double> calculateReturn(
            @RequestParam double principal,
            @RequestParam double monthly,
            @RequestParam int years) {

        double annualRate = 0.10;
        double monthlyRate = annualRate / 12;
        int months = years * 12;

        // compound interest math formula
        double futureValue = principal * Math.pow(1 + annualRate, years) 
                           + monthly * (Math.pow(1 + monthlyRate, months) - 1) / monthlyRate;

        // Round to 2 decimal
        double roundedValue = Math.round(futureValue * 100.0) / 100.0;

        // Send it back to html as JSON
        Map<String, Double> response = new HashMap<>();
        response.put("total", roundedValue);
        return response;
    }
}