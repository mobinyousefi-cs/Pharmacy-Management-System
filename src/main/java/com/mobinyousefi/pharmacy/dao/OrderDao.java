package com.mobinyousefi.pharmacy.dao;

import com.mobinyousefi.pharmacy.model.Order;
import com.mobinyousefi.pharmacy.model.OrderStatus;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

/**
 * Project: Pharmacy Management System
 * File: OrderDao.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Data access layer for order records.
 */
public class OrderDao extends BaseDao {

    public List<Order> findAll() throws SQLException {
        String sql = "SELECT id, customer_id, medicine_id, quantity, total_price, status, created_at FROM orders ORDER BY created_at DESC";
        List<Order> result = new ArrayList<>();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    public void insert(Order order) throws SQLException {
        String sql = "INSERT INTO orders(customer_id, medicine_id, quantity, total_price, status, created_at) VALUES (?,?,?,?,?,?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setLong(1, order.getCustomerId());
            ps.setLong(2, order.getMedicineId());
            ps.setInt(3, order.getQuantity());
            ps.setBigDecimal(4, order.getTotalPrice());
            ps.setString(5, order.getStatus().name());
            ps.setTimestamp(6, Timestamp.valueOf(order.getCreatedAt()));
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    order.setId(rs.getLong(1));
                }
            }
        }
    }

    public void updateStatus(long id, OrderStatus status) throws SQLException {
        String sql = "UPDATE orders SET status = ? WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, status.name());
            ps.setLong(2, id);
            ps.executeUpdate();
        }
    }

    private Order mapRow(ResultSet rs) throws SQLException {
        Long id = rs.getLong("id");
        Long customerId = rs.getLong("customer_id");
        Long medicineId = rs.getLong("medicine_id");
        int quantity = rs.getInt("quantity");
        BigDecimal totalPrice = rs.getBigDecimal("total_price");
        OrderStatus status = OrderStatus.valueOf(rs.getString("status"));
        Timestamp ts = rs.getTimestamp("created_at");
        LocalDateTime createdAt = ts.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();

        return new Order(id, customerId, medicineId, quantity, totalPrice, status, createdAt);
    }
}
