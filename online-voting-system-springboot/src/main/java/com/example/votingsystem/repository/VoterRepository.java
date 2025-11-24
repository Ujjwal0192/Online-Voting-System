package com.example.votingsystem.repository;

import com.example.votingsystem.model.Voter;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;

@Repository
public class VoterRepository {

    private final JdbcTemplate jdbcTemplate;

    public VoterRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static class VoterRowMapper implements RowMapper<Voter> {
        @Override
        public Voter mapRow(ResultSet rs, int rowNum) throws SQLException {
            Voter v = new Voter();
            v.setId(rs.getLong("id"));
            v.setUsername(rs.getString("username"));
            v.setPassword(rs.getString("password"));
            v.setHasVoted(rs.getBoolean("has_voted"));
            return v;
        }
    }

    public Voter findByUsername(String username) {
        String sql = "SELECT * FROM voters WHERE username = ?";
        try {
            return jdbcTemplate.queryForObject(sql, new VoterRowMapper(), username);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }

    public boolean existsByUsername(String username) {
        String sql = "SELECT COUNT(*) FROM voters WHERE username = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, username);
        return count != null && count > 0;
    }

    public void save(Voter voter) {
        String sql = "INSERT INTO voters (username, password, has_voted) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, voter.getUsername(), voter.getPassword(), voter.isHasVoted());
    }

    public void markVoted(Long id) {
        String sql = "UPDATE voters SET has_voted = TRUE WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
