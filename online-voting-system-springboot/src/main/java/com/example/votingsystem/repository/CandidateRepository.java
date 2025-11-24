package com.example.votingsystem.repository;

import com.example.votingsystem.model.Candidate;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class CandidateRepository {

    private final JdbcTemplate jdbcTemplate;

    public CandidateRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private static class CandidateRowMapper implements RowMapper<Candidate> {
        @Override
        public Candidate mapRow(ResultSet rs, int rowNum) throws SQLException {
            Candidate c = new Candidate();
            c.setId(rs.getLong("id"));
            c.setName(rs.getString("name"));
            c.setParty(rs.getString("party"));
            c.setDescription(rs.getString("description"));
            c.setVoteCount(rs.getInt("vote_count"));
            return c;
        }
    }

    public List<Candidate> findAll() {
        String sql = "SELECT * FROM candidates";
        return jdbcTemplate.query(sql, new CandidateRowMapper());
    }

    public Candidate findById(Long id) {
        String sql = "SELECT * FROM candidates WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new CandidateRowMapper(), id);
    }

    public void incrementVoteCount(Long id) {
        String sql = "UPDATE candidates SET vote_count = vote_count + 1 WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
