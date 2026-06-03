package com.smp500calc.smp500calculator;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.HashMap;
import java.util.Map;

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

        // Calculatescompund interestfor initial investments + monthly investments

        double futureValue = principal * Math.pow(1 + annualRate, months) + (Math.pow(1 + monthlyRate, monthly)
                - 1) / monthlyRate;

        // Rounds to 2 decimal places

        double roundedValue = (futureValue * 100.0) / 100.0;

        // Packages data into JSON and sends it back to website

        Map<String, Double> response = new HashMap<>();
        response.put("total", roundedValue);
        return response;

    }

}
