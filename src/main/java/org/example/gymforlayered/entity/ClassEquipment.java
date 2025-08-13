 package org.example.gymforlayered.entity;

public class ClassEquipment {
    private String equipId;
    private String classId;
    private String supplierId;
    private String Name;
    private String type;

    public ClassEquipment(String equipId, String classId, String supplierId, String name, String type) {
        this.equipId = equipId;
        this.classId = classId;
        this.supplierId = supplierId;
        Name = name;
        this.type = type;
    }

    public String getSupplierId() {
        return supplierId;
    }

    public void setSupplierId(String supplierId) {
        this.supplierId = supplierId;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getEquipId() {
        return equipId;
    }

    public void setEquipId(String equipId) {
        this.equipId = equipId;
    }

    public String getClassId() {
        return classId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

}