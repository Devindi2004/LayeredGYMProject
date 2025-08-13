package org.example.gymforlayered.bo.custom.impl;

import org.example.gymforlayered.bo.custom.TrainerBO;
import org.example.gymforlayered.dao.DAOFactory;
import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.TrainerDAO;
import org.example.gymforlayered.dto.TrainerDTO;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class TrainerBoImpl implements TrainerBO {
    TrainerDAO trainerDAO = (TrainerDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TRAINER);

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return trainerDAO.delete(id);
    }

    @Override
    public boolean save(TrainerDTO trainerDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into trainer values (?,?,?,?)", trainerDTO.getTrainerId(), trainerDTO.getName(), trainerDTO.getContact(), trainerDTO.getSpecialization());
    }

    @Override
    public boolean update(TrainerDTO trainerDTO) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into trainer values (?,?,?,?)", trainerDTO.getTrainerId(), trainerDTO.getName(), trainerDTO.getContact(), trainerDTO.getSpecialization());
    }

    @Override
    public ArrayList<TrainerDTO> getAllTrainer() throws SQLException, ClassNotFoundException {
        return (ArrayList<TrainerDTO>) SQLUtil.executeQuery("select * from trainer", new TrainerDTO());
    }

    @Override
    public String getNextId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select trainer_id from trainer order by trainer_id DESC limit 1");
        char tableCharactor = 'T';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            return String.format("T%03d", nextIdNumber);
        }
        return tableCharactor + "001";
    }
}
