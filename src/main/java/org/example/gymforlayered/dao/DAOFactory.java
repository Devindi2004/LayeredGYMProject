package org.example.gymforlayered.dao;


import org.example.gymforlayered.dao.custom.impl.*;

public class DAOFactory {
    private static DAOFactory daoFactory;
    private DAOFactory() {}
    public static DAOFactory getInstance() {
        return (daoFactory==null)?new DAOFactory():daoFactory;
    }
    public enum DAOTypes {
    MEMBER,DIAT_PLAN,TRAINER,ATTENDANCE,SUPPLIMENT,SUPPLIER,CLASS
    }
    public SuperDAO getDAO(DAOTypes daoType) {
        switch(daoType){
            case MEMBER:
                return new MemberDaoImpl();
            case DIAT_PLAN:
                return new DiatPlanDaoImpl();
            case TRAINER:
                return new TrainerDaoImpl();
            case SUPPLIMENT:
                return new SupplementDaoImpl();
            case SUPPLIER:
                return new SupplierDaoImpl();
            case CLASS:
                return new ClassDaoImpl();
                case ATTENDANCE:
                    return new AttendanceDaoImpl();
            default:
                return null;
        }
    }
}
