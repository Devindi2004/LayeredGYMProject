package org.example.gymforlayered.dao.custom;

import javafx.collections.ObservableList;
import org.example.gymforlayered.dao.CrudDAO;
import org.example.gymforlayered.entity.Member;

import java.sql.SQLException;
import java.util.ArrayList;

public interface MemberDAO extends CrudDAO<Member> {
    ArrayList<Member> getAll() throws SQLException, ClassNotFoundException;

    ObservableList Allclassid();
}
