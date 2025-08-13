package org.example.gymforlayered.dao.custom.impl;

import org.example.gymforlayered.dao.SQLUtil;
import org.example.gymforlayered.dao.custom.MemberDAO;
import org.example.gymforlayered.dto.MemberDTO;
import org.example.gymforlayered.entity.DietPlan;
import org.example.gymforlayered.entity.Member;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberDaoImpl implements MemberDAO {
    @Override
    public boolean save(Member m) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("insert into member values (?,?,?,?,?,?)", m.getMemberId(),m.getDietPlanId(),m.getName(),m.getEmail(),m.getPhone(),m.getAge());
        }

    @Override
    public boolean update(Member m) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("update member set diat_plan_id = ?,name = ?, email = ? ,phone = ?,age = ? WHERE member_id = ?", m.getDietPlanId(),m.getName(),m.getEmail(),m.getPhone(),m.getAge(),m.getMemberId());

    }

    @Override
    public boolean exist(String id) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean delete(String id) throws SQLException, ClassNotFoundException {
        return SQLUtil.executeUpdate("delete from member where member_id = ?", id);
    }

    @Override
    public String generateNewId() throws SQLException, ClassNotFoundException {
        ResultSet rs = SQLUtil.executeQuery("select member_id from member order by member_id DESC limit 1");
        char tableCharactor = 'M';
        if (rs.next()) {
            String lastId = rs.getString(1);
            String lastIdNumberString = lastId.substring(1);
            int lastIdNumber = Integer.parseInt(lastIdNumberString);
            int nextIdNumber = lastIdNumber + 1;
            return String.format("M%03d", nextIdNumber);
        }
        return tableCharactor + "001";
    }

    @Override
    public Member search(String id) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public ArrayList<DietPlan> getAll() throws SQLException, ClassNotFoundException {
        ResultSet resultSet = SQLUtil.executeQuery("select * from member");
        ArrayList<MemberDTO> memberDTOS = new ArrayList<>();
        while (resultSet.next()) {
            MemberDTO m = new MemberDTO(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getString(6)

            );
            memberDTOS.add(m);
        }
        return memberDTOS;
    }
}
