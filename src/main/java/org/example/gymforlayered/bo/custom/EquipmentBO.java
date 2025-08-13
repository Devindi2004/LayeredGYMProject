package org.example.gymforlayered.bo.custom;

import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.dto.EquipmentDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface EquipmentBO extends SuperBO {
    ArrayList<EquipmentDTO> getAllequipment() throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException, ClassNotFoundException;

    boolean delete(String id) throws SQLException, ClassNotFoundException;

    boolean save(EquipmentDTO equipmentDTO) throws SQLException, ClassNotFoundException;

    boolean update(EquipmentDTO equipmentDTO) throws SQLException, ClassNotFoundException;
}
