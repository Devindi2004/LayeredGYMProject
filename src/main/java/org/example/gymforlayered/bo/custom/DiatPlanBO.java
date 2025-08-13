package org.example.gymforlayered.bo.custom;

import javafx.collections.ObservableList;
import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.dto.DietPlanDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface DiatPlanBO extends SuperBO {
    ArrayList<DietPlanDTO> getAllDiatPlan() throws SQLException, ClassNotFoundException;

    boolean delete(String id) throws SQLException, ClassNotFoundException;

    String getNextId() throws SQLException, ClassNotFoundException;

    boolean saveDietPlan(DietPlanDTO dietPlanDTO) throws SQLException, ClassNotFoundException;

    boolean update(DietPlanDTO dietPlanDTO) throws SQLException, ClassNotFoundException;

    ObservableList getAllDiatPlanId() throws SQLException, ClassNotFoundException;
}
