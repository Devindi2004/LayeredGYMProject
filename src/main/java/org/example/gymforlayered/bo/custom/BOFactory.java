package org.example.gymforlayered.bo.custom;


import org.example.gymforlayered.bo.SuperBO;
import org.example.gymforlayered.bo.custom.impl.*;

public class BOFactory {

    private static BOFactory boFactory;
    private BOFactory(){

    }
    public static BOFactory getBoFactory(){
        return (boFactory == null) ? new BOFactory() : boFactory;
    }
    public enum BOTypes{
        MEMBER,DIAT_PLAN,TRAINER,ATTENDANCE,SUPPLIMENT,SUPPLIER,CLASS,EQUIPMENT,ORDER,SESSION
        ,PAYMENT
    }
    public SuperBO getBO(BOTypes boType) {
        switch(boType){
                case MEMBER:
                return new MemberBoImpl();
                case DIAT_PLAN:
                return new DiatPlanBOImpl();
                case TRAINER:
                    return new TrainerBoImpl();
                case ATTENDANCE:
                    return new AttendanceBoImpl();
                case SUPPLIMENT:
                    return new SupplementBoImpl();
                case SUPPLIER:
                    return new SupplierBoImpl();
            case CLASS:
                return new ClassBoImpl();
                case EQUIPMENT:
                    return new EquipmentBoImpl();
            case ORDER:
                return new OrderBoImpl();
                case SESSION:
                    return new SessionBoImpl();
                    case PAYMENT:
                        return new PaymentBoImpl();
            default:
                return null;
        }
    }
}
