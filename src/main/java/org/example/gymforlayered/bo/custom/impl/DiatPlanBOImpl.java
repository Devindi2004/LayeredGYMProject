package org.example.gymforlayered.bo.custom.impl;

import javafx.collections.ObservableList;
import org.example.gymforlayered.bo.custom.DiatPlanBO;
import org.example.gymforlayered.dao.DAOFactory;
import org.example.gymforlayered.dao.custom.DiatPlanDAO;
import org.example.gymforlayered.dao.custom.MemberDAO;
import org.example.gymforlayered.dto.DietPlanDTO;
import org.example.gymforlayered.entity.DietPlan;

import java.sql.SQLException;
import java.util.ArrayList;

public class DiatPlanBOImpl implements DiatPlanBO {
    DiatPlanDAO diatPlanDAO = (DiatPlanDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.DIAT_PLAN);
    @Override
    public ArrayList<DietPlanDTO> getAllDiatPlan() throws SQLException, ClassNotFoundException {
        ArrayList<DietPlan> dietPlans =  diatPlanDAO.getAll();
        ArrayList<DietPlanDTO> observableList = new ArrayList<>();
        for (DietPlan d : dietPlans) {
            observableList.add(new DietPlanDTO(d.getDietPlanId(), d.getPlanName(), d.getFood(), d.getDrink()));
        }
        return observableList;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return diatPlanDAO.delete(id);
    }

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
        return diatPlanDAO.generateNewId();
    }

    @Override
    public boolean saveDietPlan(DietPlanDTO dietPlanDTO) throws SQLException, ClassNotFoundException {
        return diatPlanDAO.save(new DietPlan(dietPlanDTO.getDietPlanId(), dietPlanDTO.getPlanName(), dietPlanDTO.getFood(), dietPlanDTO.getDrink()));
    }

    @Override
    public boolean update(DietPlanDTO dietPlanDTO) throws SQLException, ClassNotFoundException {
        return diatPlanDAO.update(new DietPlan(dietPlanDTO.getDietPlanId(), dietPlanDTO.getPlanName(), dietPlanDTO.getFood(), dietPlanDTO.getDrink()));
    }

    @Override
    public ObservableList getAllDiatPlanId() throws SQLException, ClassNotFoundException {
        return diatPlanDAO.getAllDiatPlanId();
    }
}
