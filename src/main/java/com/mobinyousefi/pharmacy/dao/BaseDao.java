package com.mobinyousefi.pharmacy.dao;

import com.mobinyousefi.pharmacy.db.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Project: Pharmacy Management System
 * File: BaseDao.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Base DAO abstraction providing JDBC connection utility.
 */
public abstract class BaseDao {

    protected Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }
}
