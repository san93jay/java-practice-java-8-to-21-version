package com.sanjay.practice.java8updates.streamapi;

public class StudentDepartment {
    private String dptName;
    private String dptType;
    private String deptHead;

    public String getDptName() {
        return dptName;
    }

    public void setDptName(String dptName) {
        this.dptName = dptName;
    }

    public String getDptType() {
        return dptType;
    }

    public void setDptType(String dptType) {
        this.dptType = dptType;
    }

    public String getDeptHead() {
        return deptHead;
    }

    public void setDeptHead(String deptHead) {
        this.deptHead = deptHead;
    }

    @Override
    public String toString() {
        return "StudentDepartment{" +
                "dptName='" + dptName + '\'' +
                ", dptType='" + dptType + '\'' +
                ", deptHead='" + deptHead + '\'' +
                '}';
    }
}
