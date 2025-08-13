package org.example.gymforlayered.bo.custom.impl;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import org.example.gymforlayered.bo.custom.ClassBO;
import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dto.ClassDTO;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ClassBoImpl implements ClassBO {
    @Override
    public ObservableList getAllClass() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select class_id from class");
        ObservableList list = FXCollections.observableArrayList();

        while (rs.next()) {
            list.add(rs.getString("class_id"));
        }
        return list;
    }

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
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
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from class where class_id = ?",id);

    }

    @Override
    public boolean update(ClassDTO c) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("UPDATE class SET time = ?, shedule_date = ? WHERE class_id = ?",c.getTime(),c.getDuration(),c.getClassId());

    }

    @Override
    public boolean save(ClassDTO c) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("UPDATE class SET time = ?, shedule_date = ? WHERE class_id = ?",c.getTime(),c.getDuration(),c.getClassId());
    }

    @Override
    public ObservableList Allclassid() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select class_id from class");
        ObservableList list = FXCollections.observableArrayList();

        while (rs.next()) {
            list.add(rs.getString("class_id"));
        }
        return list;
    }
}
