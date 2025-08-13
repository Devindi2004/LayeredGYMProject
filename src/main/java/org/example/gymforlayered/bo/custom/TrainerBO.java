package org.example.gymforlayered.bo.custom;

import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.dto.TrainerDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface TrainerBO extends SuperBO {
    boolean delete(String id) throws SQLException, ClassNotFoundException;

    boolean save(TrainerDTO trainerDTO) throws SQLException, ClassNotFoundException;

    boolean update(TrainerDTO trainerDTO) throws SQLException, ClassNotFoundException;

    ArrayList<TrainerDTO> getAllTrainer() throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException, ClassNotFoundException;
}
