package org.example.gymforlayered.bo.custom;

import javafx.collections.ObservableList;
import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.dto.SupplierDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface SupplierBO extends SuperBO {
    ArrayList<SupplierDTO> getAllSupplier() throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException, ClassNotFoundException;

    boolean delete(String id) throws SQLException, ClassNotFoundException;

    boolean save(SupplierDTO supplierDTO) throws SQLException, ClassNotFoundException;

    boolean update(SupplierDTO supplierDTO) throws SQLException, ClassNotFoundException;

    ObservableList AllSupplierI() throws SQLException, ClassNotFoundException;
}
