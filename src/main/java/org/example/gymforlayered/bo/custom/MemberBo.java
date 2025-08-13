package org.example.gymforlayered.bo.custom;

import javafx.collections.ObservableList;
import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.dto.MemberDTO;

import java.sql.SQLException;
import java.util.ArrayList;

public interface MemberBo extends SuperBO {
    ArrayList<MemberDTO> getAllmember() throws SQLException, ClassNotFoundException;

    boolean saveMember(MemberDTO memberDTO) throws SQLException, ClassNotFoundException;

    boolean update(MemberDTO memberDTO) throws SQLException, ClassNotFoundException;

    boolean delete(String id) throws SQLException, ClassNotFoundException;

    String getnextId() throws SQLException, ClassNotFoundException;

    ObservableList Allclassid();
}
