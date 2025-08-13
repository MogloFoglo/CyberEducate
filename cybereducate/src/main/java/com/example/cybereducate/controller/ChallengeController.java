package com.example.cybereducate.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ChallengeController {

    private int score = 0;
    private String challengeText = "Wklv lv d whvw phvvdjh"; // "This is a test message" shifted by 3

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("score", score);
        return "index";
    }

    @GetMapping("/challenge")
    public String challenge(Model model) {
        model.addAttribute("cipherText", challengeText);
        return "challenge";
    }

    @PostMapping("/challenge")
    public String submitAnswer(@RequestParam String answer, Model model) {
        if (answer.equalsIgnoreCase("This is a test message")) {
            score += 10;
            model.addAttribute("result", "Correct! +10 points.");
        } else {
            model.addAttribute("result", "Incorrect. Try again.");
        }
        model.addAttribute("score", score);
        return "index";
    }
}
