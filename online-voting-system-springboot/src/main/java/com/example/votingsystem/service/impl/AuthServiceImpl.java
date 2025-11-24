package com.example.votingsystem.service.impl;

import com.example.votingsystem.model.Voter;
import com.example.votingsystem.repository.VoterRepository;
import com.example.votingsystem.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final VoterRepository voterRepository;

    public AuthServiceImpl(VoterRepository voterRepository) {
        this.voterRepository = voterRepository;
    }

    @Override
    public Voter login(String username, String password) {
        Voter voter = voterRepository.findByUsername(username);
        if (voter != null && voter.getPassword().equals(password)) {
            return voter;
        }
        return null;
    }

    @Override
    public boolean isAdmin(Voter voter) {
        // simple rule: username "admin" is administrator
        return voter != null && "admin".equalsIgnoreCase(voter.getUsername());
    }
}
