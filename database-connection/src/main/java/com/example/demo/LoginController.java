package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@Controller
public class LoginController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private LoginLogRepository logRepo;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(
        @RequestParam String username,
        @RequestParam String password,
        Model model
    ) {
        // Username rule: letters and spaces only
        if (!username.matches("^[a-zA-Z ]+$")) {
            model.addAttribute("error", "Username must contain only letters and spaces.");
            return "register";
        }

        // Password rule: 4 to 16 characters
        if (password.length() < 4 || password.length() > 16) {
            model.addAttribute("error", "Password must be between 4 and 16 characters.");
            return "register";
        }

        // Password rule: at least one special character
        if (!password.matches(".*[^a-zA-Z0-9].*")) {
            model.addAttribute("error", "Password must contain at least one special character.");
            return "register";
        }

        // Password rule: at least one number
        if (!password.matches(".*[0-9].*")) {
            model.addAttribute("error", "Password must contain at least one number.");
            return "register";
        }

        // Password rule: at least one capital letter
        if (!password.matches(".*[A-Z].*")) {
            model.addAttribute("error", "Password must contain at least one capital letter.");
            return "register";
        }

        try {
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setPassword(password);
            repo.save(newUser);

            model.addAttribute("success", "Registration successful! Please log in.");
            return "login";
        } catch (Exception e) {
            model.addAttribute("error", "Registration failed: " + e.getMessage());
            return "register";
        }
    }

    @PostMapping("/login")
    public String login(
        @RequestParam String username,
        @RequestParam String password,
        Model model
    ) {
        String status = "FAILED";
        try {
            User user = repo.findByUsernameAndPassword(username, password);

            if (user != null) {
                status = "SUCCESS";
                model.addAttribute("username", user.getUsername());
                
                saveLog(username, status);
                
                model.addAttribute("logs", logRepo.findAll());
                return "welcome";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        saveLog(username, status);
        model.addAttribute("error", "Invalid Credentials");
        return "login";
    }

    private void saveLog(String username, String status) {
        try {
            LoginLog log = new LoginLog();
            log.setUsername(username);
            log.setLoginTime(LocalDateTime.now());
            log.setStatus(status);
            logRepo.save(log);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}