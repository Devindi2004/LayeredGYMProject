package org.example.gymforlayered.bo.custom;

import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.dto.SupplementDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface SupplementBO extends SuperBO {
    ArrayList<SupplementDTO> getAllSuppliment();

    String getNextId() throws SQLException, ClassNotFoundException;

    boolean delete(String id) throws SQLException, ClassNotFoundException;

    boolean save(SupplementDTO supplementDTO) throws SQLException, ClassNotFoundException;

    boolean update(SupplementDTO supplementDTO) throws SQLException, ClassNotFoundException;
}
