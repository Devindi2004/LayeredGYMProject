package org.example.gymforlayered.dao.custom;

import javafx.collections.ObservableList;
import org.example.gymforlayered.dao.CrudDAO;
import org.example.gymforlayered.entity.DietPlan;

import java.sql.SQLException;

public interface DiatPlanDAO extends CrudDAO<DietPlan> {
    ObservableList getAllDiatPlanId() throws SQLException, ClassNotFoundException;
}
