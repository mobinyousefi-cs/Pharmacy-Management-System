package com.mobinyousefi.pharmacy.dao;

import com.mobinyousefi.pharmacy.model.Doctor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Project: Pharmacy Management System
 * File: DoctorDao.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Data access layer for doctor records.
 */
public class DoctorDao extends BaseDao {

    public List<Doctor> findAll() throws SQLException {
        String sql = "SELECT id, full_name, specialization, contact_number FROM doctors ORDER BY full_name";
        List<Doctor> result = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    public void insert(Doctor doctor) throws SQLException {
        String sql = "INSERT INTO doctors(full_name, specialization, contact_number) VALUES (?,?,?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getContactNumber());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    doctor.setId(rs.getLong(1));
                }
            }
        }
    }

    public void update(Doctor doctor) throws SQLException {
        String sql = "UPDATE doctors SET full_name = ?, specialization = ?, contact_number = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, doctor.getFullName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getContactNumber());
            ps.setLong(4, doctor.getId());
            ps.executeUpdate();
        }
    }

    public void delete(long id) throws SQLException {
        String sql = "DELETE FROM doctors WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    private Doctor mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String fullName = rs.getString("full_name");
        String specialization = rs.getString("specialization");
        String contactNumber = rs.getString("contact_number");
        return new Doctor(id, fullName, specialization, contactNumber);
    }
}
