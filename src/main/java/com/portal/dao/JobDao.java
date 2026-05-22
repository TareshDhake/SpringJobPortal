package com.portal.dao;

import com.portal.model.Job;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class JobDao {
    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(Job job){
        String sql = "INSERT INTO jobs (title, company, description) VALUES (?, ?, ?)";
        return jdbcTemplate.update(sql, job.getTitle(), job.getCompany(), job.getDescription());
    }

    public int delete(int id){
        String sql = "DELETE FROM jobs WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }

    public List<Job> getAllJobs() {
        return jdbcTemplate.query("SELECT * FROM jobs", new RowMapper<Job>() {
            @Override
            public Job mapRow(ResultSet rs, int rowNum) throws SQLException {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setTitle(rs.getString("title"));
                job.setCompany(rs.getString("company"));
                job.setDescription(rs.getString("description"));
                return job;
            }
        });
    }
}
