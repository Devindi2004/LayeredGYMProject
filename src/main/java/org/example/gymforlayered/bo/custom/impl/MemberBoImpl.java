package org.example.gymforlayered.bo.custom.impl;

import javafx.collections.ObservableList;
import org.example.gymforlayered.bo.custom.MemberBo;
import org.example.gymforlayered.dao.DAOFactory;
import org.example.gymforlayered.dao.custom.MemberDAO;
import org.example.gymforlayered.dto.MemberDTO;
import org.example.gymforlayered.entity.Member;

import java.sql.SQLException;
import java.util.ArrayList;

public class MemberBoImpl implements MemberBo {
    MemberDAO memberDAO = (MemberDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.MEMBER);

    @Override
    public ArrayList<MemberDTO> getAllmember() throws SQLException, ClassNotFoundException {
        ArrayList<Member> members = memberDAO.getAll(); // <Member>
        ArrayList<MemberDTO> observableList = new ArrayList<>(); // <MemberDTO>
        for (Member m : members) {
            observableList.add(new MemberDTO(m.getMemberId(), m.getName(), m.getAge(), m.getPhone(), m.getEmail(), m.getDietPlanId())); // <MemberDTO>
        }
        return observableList;

    }

    @Override
    public boolean saveMember(MemberDTO m) throws SQLException, ClassNotFoundException {
        return memberDAO.save(new Member(m.getMemberId(), m.getName(), m.getAge(), m.getPhone(), m.getEmail(), m.getDietPlanId()));
    }

    @Override
    public boolean update(MemberDTO m) throws SQLException, ClassNotFoundException {
        return memberDAO.update(new Member(m.getMemberId(), m.getName(), m.getAge(), m.getPhone(), m.getEmail(), m.getDietPlanId()));

    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return memberDAO.delete(id);
    }

    @Override
    public String getnextId() throws SQLException, ClassNotFoundException {
        return memberDAO.generateNewId();
    }

    @Override
    public ObservableList Allclassid() {
        return memberDAO.Allclassid();
    }

}
