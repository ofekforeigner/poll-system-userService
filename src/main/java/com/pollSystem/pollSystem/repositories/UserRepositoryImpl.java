package com.pollSystem.pollSystem.repositories;

import com.pollSystem.pollSystem.entities.User;
import com.pollSystem.pollSystem.repositories.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Objects;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private static final String TABLE_NAME = "users";

    @Autowired
    JdbcTemplate jdbcTemplate;

    // CREATE
    @Override
    public User createUser(User user) {
        String sql = "INSERT INTO " + TABLE_NAME + " (first_name, last_name, email, age, address, joining_date) VALUES (?, ?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, user.getFirstName());
            ps.setString(2, user.getLastName());
            ps.setString(3, user.getEmail());
            ps.setInt(4, user.getAge());
            ps.setString(5, user.getAddress());
            ps.setDate(6, Date.valueOf(user.getJoiningDate()));

            return ps;
        }, keyHolder);

        // Check if generated ID exists
        Number generatedId = keyHolder.getKey();

        if (generatedId == null) {
            throw new RuntimeException("Failed to generate user ID");
        }

        user.setId(generatedId.longValue());

        return user;
    }

    // READ: Get user by ID
    @Override
    public User getUserById(Long id) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE id = ?";

        return jdbcTemplate.queryForObject(sql, new UserMapper(), id);
    }

    // READ: Get all users
    @Override
    public List<User> getAllUsers() {
        String sql = "SELECT * FROM " + TABLE_NAME;

        return jdbcTemplate.query(sql, new UserMapper());
    }

    // UPDATE
    @Override
    public int updateUser(User user) {
        String sql = "UPDATE " + TABLE_NAME + " SET first_name = ?, last_name = ?, email = ?, age = ?, address = ?, joining_date = ? WHERE id = ?";

        return jdbcTemplate.update(
                sql,
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getAge(),
                user.getAddress(),
                Date.valueOf(user.getJoiningDate()),
                user.getId()
        );
    }

    // DELETE
    @Override
    public int deleteUser(Long id) {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE id = ?";

        return jdbcTemplate.update(sql, id);
    }

    @Override
    public Boolean existsById(Long id) {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new UserMapper(), id) != null;
    }

}
