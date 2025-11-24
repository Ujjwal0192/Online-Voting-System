package com.example.votingsystem.controller;

import com.example.votingsystem.model.Candidate;
import com.example.votingsystem.model.Voter;
import com.example.votingsystem.service.VoteService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class VoterController {

    private final VoteService voteService;

    public VoterController(VoteService voteService) {
        this.voteService = voteService;
    }

    @GetMapping("/voter/dashboard")
    public String dashboard(HttpSession session, Model model) {
        Voter voter = (Voter) session.getAttribute("currentUser");
        if (voter == null) {
            return "redirect:/login";
        }
        List<Candidate> candidates = voteService.listCandidates();
        model.addAttribute("voter", voter);
        model.addAttribute("candidates", candidates);
        return "voter-dashboard";
    }

    @PostMapping("/voter/vote")
    public String vote(@RequestParam("candidateId") Long candidateId,
                       HttpSession session,
                       Model model) {

        Voter voter = (Voter) session.getAttribute("currentUser");
        if (voter == null) {
            return "redirect:/login";
        }

        boolean success = voteService.castVote(voter, candidateId);
        if (!success) {
            model.addAttribute("error", "You have already voted or an error occurred.");
        } else {
            model.addAttribute("message", "Vote cast successfully!");
        }
        List<Candidate> candidates = voteService.listCandidates();
        model.addAttribute("voter", voter);
        model.addAttribute("candidates", candidates);
        return "voter-dashboard";
    }
}
