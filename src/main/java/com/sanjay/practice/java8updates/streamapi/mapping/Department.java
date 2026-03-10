package com.sanjay.practice.java8updates.streamapi.mapping;

public class Department {
    private int id;
    private String dptName;
    private String type;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDptName() {
        return dptName;
    }

    public void setDptName(String dptName) {
        this.dptName = dptName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Department(int id, String dptName, String type) {
        this.id = id;
        this.dptName = dptName;
        this.type = type;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", dptName='" + dptName + '\'' +
                ", type='" + type + '\'' +
                '}';
    }
}
