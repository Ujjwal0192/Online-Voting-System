package com.example.votingsystem.service.impl;

import com.example.votingsystem.model.Candidate;
import com.example.votingsystem.model.Voter;
import com.example.votingsystem.repository.CandidateRepository;
import com.example.votingsystem.repository.VoterRepository;
import com.example.votingsystem.service.VoteService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoteServiceImpl implements VoteService {

    private final CandidateRepository candidateRepository;
    private final VoterRepository voterRepository;

    public VoteServiceImpl(CandidateRepository candidateRepository, VoterRepository voterRepository) {
        this.candidateRepository = candidateRepository;
        this.voterRepository = voterRepository;
    }

    @Override
    public List<Candidate> listCandidates() {
        return candidateRepository.findAll();
    }

    @Override
    public boolean castVote(Voter voter, Long candidateId) {
        if (voter == null) {
            return false;
        }
        if (voter.isHasVoted()) {
            return false;
        }
        candidateRepository.incrementVoteCount(candidateId);
        voterRepository.markVoted(voter.getId());
        voter.setHasVoted(true);
        return true;
    }
}
