package org.example.gymforlayered.dao.custom.impl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.DiatPlanDAO;
import org.example.gymforlayered.entity.DietPlan;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DiatPlanDaoImpl implements DiatPlanDAO {


    @Override
    public ArrayList<DietPlan> getAll() throws SQLException, ClassNotFoundException {
        return (ArrayList<DietPlan>) SQLUtil.executeQuery("select * from diat_plan");
    }

    @Override
    public boolean save(DietPlan d) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into diat_plan values (?,?,?,?)", d.getDietPlanId(), d.getPlanName(), d.getFood(), d.getDrink());

    }

    @Override
    public boolean update(DietPlan d) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("update diat_plan set plan_name = ?, food = ?,drink = ? WHERE diat_plan_id = ?", d.getPlanName(), d.getFood(), d.getDrink(), d.getDietPlanId());
    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from diat_plan where diat_plan_id = ?", id);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select diat_plan_id from diat_plan order by diat_plan_id DESC limit 1");
        char tableCharactor = 'D';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            return String.format("D%03d", nextIdNumber);
        }
        return tableCharactor + "001";
    }

    @Override
    public DietPlan search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public ObservableList getAllDiatPlanId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select diat_plan_id from diat_plan");
        ObservableList list = FXCollections.observableArrayList();

        while (rs.next()) {
            list.add(rs.getString("diat_plan_id"));
        }
        return list;
    }
}
