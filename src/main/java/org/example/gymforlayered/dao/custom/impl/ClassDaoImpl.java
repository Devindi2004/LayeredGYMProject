package org.example.gymforlayered.dao.custom.impl;

import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.ClassDAO;
import org.example.gymforlayered.entity.Classes;
import org.example.gymforlayered.entity.DietPlan;


import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClassDaoImpl implements ClassDAO {


    @Override
    public ArrayList<DietPlan> getAll() throws SQLException, ClassNotFoundException {
        return (ArrayList<Classes>) SQLUtil.executeQuery("select * from class");
    }

    @Override
    public boolean save(Classes c) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into class values (?,?,?)",c.getClassId(),c.getTime(),c.getDuration());

    }

    @Override
    public boolean update(Classes c) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into class values (?,?,?)",c.getClassId(),c.getTime(),c.getDuration());

    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from class where class_id = ?",id);

    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select class_id from class order by class_id DESC limit 1");
        char tableCharactor ='C';
        if(rs.next()){
            String lastId =rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            String nextIdString =String.format("C%03d", nextIdNumber);
            return nextIdString;
        }
        return tableCharactor+"001";
    }

    @Override
    public Classes search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }
}
