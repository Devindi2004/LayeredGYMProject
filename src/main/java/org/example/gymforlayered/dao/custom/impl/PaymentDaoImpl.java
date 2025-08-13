package org.example.gymforlayered.dao.custom.impl;

import org.example.gymforlayered.dao.custom.PaymentDAO;
import org.example.gymforlayered.entity.DietPlan;
import org.example.gymforlayered.entity.Payment;

import java.sql.SQLException;
import java.util.ArrayList;

public class PaymentDaoImpl implements PaymentDAO {
    @Override
    public ArrayList<DietPlan> getAll() throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public boolean save(Payment customerDTO) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean update(Payment customerDTO) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        return "";
    }

    @Override
    public Payment search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
