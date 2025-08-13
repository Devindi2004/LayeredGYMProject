package org.example.gymforlayered.bo.custom;

import javafx.collections.ObservableList;
import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.dto.ClassDTO;

import java.sql.SQLException;

public interface ClassBO extends SuperBO {
    ObservableList getAllClass() throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException, ClassNotFoundException;

    boolean delete(String id) throws SQLException, ClassNotFoundException;

    boolean update(ClassDTO classInfoDTO) throws SQLException, ClassNotFoundException;

    boolean save(ClassDTO classDTO) throws SQLException, ClassNotFoundException;

    ObservableList Allclassid() throws SQLException, ClassNotFoundException;
}
