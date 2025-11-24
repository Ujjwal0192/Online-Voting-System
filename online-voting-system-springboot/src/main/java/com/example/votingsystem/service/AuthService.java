package com.example.votingsystem.service;

import com.example.votingsystem.model.Voter;

public interface AuthService {
    Voter login(String username, String password);
    boolean isAdmin(Voter voter);
}
