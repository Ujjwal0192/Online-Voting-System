package com.example.votingsystem.controller;

import com.example.votingsystem.model.Candidate;
import com.example.votingsystem.model.Voter;
import com.example.votingsystem.service.AuthService;
import com.example.votingsystem.service.VoteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class AdminController {

    private final VoteService voteService;
    private final AuthService authService;

    public AdminController(VoteService voteService, AuthService authService) {
        this.voteService = voteService;
        this.authService = authService;
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session, Model model) {
        Voter voter = (Voter) session.getAttribute("currentUser");
        Boolean isAdmin = (Boolean) session.getAttribute("isAdmin");

        if (voter == null || isAdmin == null || !isAdmin) {
            return "redirect:/login";
        }

        List<Candidate> candidates = voteService.listCandidates();
        model.addAttribute("admin", voter);
        model.addAttribute("candidates", candidates);
        return "admin-dashboard";
    }

}
