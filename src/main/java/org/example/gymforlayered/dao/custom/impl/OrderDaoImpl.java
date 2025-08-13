package org.example.gymforlayered.dao.custom.impl;

import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.OrderDAO;
import org.example.gymforlayered.dto.OrderDTO;
import org.example.gymforlayered.entity.DietPlan;
import org.example.gymforlayered.entity.Order;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class OrderDaoImpl implements OrderDAO {
    @Override
    public ArrayList<DietPlan> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.executeQuery("select * from orders");
        ArrayList<OrderDTO> orderDTOS = new ArrayList<>();
        while (resultSet.next()) {
            OrderDTO o = new OrderDTO(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5)

            );
            orderDTOS.add(o);
        }
        return orderDTOS;
    }

    @Override
    public boolean save(Order customerDTO) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean update(Order o) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("update orders set member_id = ?, name = ?,date = ?, amount = ? WHERE order_id = ?", o.getMemberId(),o.getName(),o.getDate(),o.getAmount(),o.getOrderId());
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from orders where order_id = ?", id);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select order_id from orders order by order_id DESC limit 1");
        char tableCharactor = 'O';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            return String.format("O%03d", nextIdNumber);
        }

        return tableCharactor + "001";
    }

    @Override
    public Order search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
