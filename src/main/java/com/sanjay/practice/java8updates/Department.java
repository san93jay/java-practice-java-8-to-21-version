package com.sanjay.practice.java8updates;

import lombok.Data;

@Data
public class Department {
    private String deptName;
    private int deptId;
    private String deptType;

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public String getDeptType() {
        return deptType;
    }

    public void setDeptType(String deptType) {
        this.deptType = deptType;
    }

    public Department(String deptName, int deptId, String deptType) {
        this.deptName = deptName;
        this.deptId = deptId;
        this.deptType = deptType;
    }

    @Override
    public String toString() {
        return "Department{" +
                "deptName='" + deptName + '\'' +
                ", deptId=" + deptId +
                ", deptType='" + deptType + '\'' +
                '}';
    }
}
