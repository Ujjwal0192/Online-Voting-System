package com.example.votingsystem.controller;
import com.example.votingsystem.repository.VoterRepository;
import com.example.votingsystem.model.Voter;
import com.example.votingsystem.service.AuthService;
import org.springframework.beans.factory.annotation.Value;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final AuthService authService;
    private final VoterRepository voterRepository;
    @Value("${app.admin.token:MY_ADMIN_TOKEN_2024}")
    private String adminTokenSecret;
    public AuthController(AuthService authService, VoterRepository voterRepository) {
        this.authService = authService;
        this.voterRepository = voterRepository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/login";
    }

    @GetMapping("/signup")
    public String signupPage() {
        return "signup";
    }

    @PostMapping("/signup")
    public String doSignup(@RequestParam String username,
                           @RequestParam String password,
                           Model model) {

        // check if username exists
        if (voterRepository.existsByUsername(username)) {
            model.addAttribute("error", "Username already taken");
            return "signup";
        }

        Voter voter = new Voter();
        voter.setUsername(username);
        voter.setPassword(password); // NOTE: for real projects, hash this!
        voter.setHasVoted(false);

        voterRepository.save(voter);

        model.addAttribute("message", "Signup successful! Please login.");
        return "login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam(required = false) String adminToken,
                          Model model,
                          HttpSession session) {

        Voter voter = authService.login(username, password);
        if (voter == null) {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }

        // Decide if this login is admin based on token
        boolean isAdmin = adminToken != null && adminToken.equals(adminTokenSecret);

        session.setAttribute("currentUser", voter);
        session.setAttribute("isAdmin", isAdmin);

        if (isAdmin) {
            return "redirect:/admin/dashboard";
        } else {
            return "redirect:/voter/dashboard";
        }
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
