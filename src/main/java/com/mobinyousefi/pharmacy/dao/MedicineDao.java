package com.mobinyousefi.pharmacy.dao;

import com.mobinyousefi.pharmacy.model.Medicine;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Project: Pharmacy Management System
 * File: MedicineDao.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Data access layer for medicine records.
 */
public class MedicineDao extends BaseDao {

    public List<Medicine> findAll() throws SQLException {
        String sql = "SELECT id, name, manufacturer, unit_price, stock_quantity FROM medicines ORDER BY name";
        List<Medicine> result = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Medicine medicine = mapRow(rs);
                result.add(medicine);
            }
        }
        return result;
    }

    public Medicine findById(long id) throws SQLException {
        String sql = "SELECT id, name, manufacturer, unit_price, stock_quantity FROM medicines WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    public void insert(Medicine medicine) throws SQLException {
        String sql = "INSERT INTO medicines(name, manufacturer, unit_price, stock_quantity) VALUES (?,?,?,?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, medicine.getName());
            ps.setString(2, medicine.getManufacturer());
            ps.setBigDecimal(3, medicine.getUnitPrice());
            ps.setInt(4, medicine.getStockQuantity());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    medicine.setId(rs.getLong(1));
                }
            }
        }
    }

    public void update(Medicine medicine) throws SQLException {
        String sql = "UPDATE medicines SET name = ?, manufacturer = ?, unit_price = ?, stock_quantity = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, medicine.getName());
            ps.setString(2, medicine.getManufacturer());
            ps.setBigDecimal(3, medicine.getUnitPrice());
            ps.setInt(4, medicine.getStockQuantity());
            ps.setLong(5, medicine.getId());
            ps.executeUpdate();
        }
    }

    public void delete(long id) throws SQLException {
        String sql = "DELETE FROM medicines WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }

    public void updateStock(long id, int newQuantity) throws SQLException {
        String sql = "UPDATE medicines SET stock_quantity = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, newQuantity);
            ps.setLong(2, id);
            ps.executeUpdate();
        }
    }

    private Medicine mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        String name = rs.getString("name");
        String manufacturer = rs.getString("manufacturer");
        BigDecimal unitPrice = rs.getBigDecimal("unit_price");
        int stockQuantity = rs.getInt("stock_quantity");

        return new Medicine(id, name, manufacturer, unitPrice, stockQuantity);
    }
}
