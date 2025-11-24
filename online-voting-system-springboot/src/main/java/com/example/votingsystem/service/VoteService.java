package com.example.votingsystem.service;

import com.example.votingsystem.model.Candidate;
import com.example.votingsystem.model.Voter;

import java.util.List;

public interface VoteService {
    List<Candidate> listCandidates();
    boolean castVote(Voter voter, Long candidateId);
}
