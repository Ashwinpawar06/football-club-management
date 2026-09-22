package com.footballmanager.model;

public class Playerprofilemodel {
    private String name;
    private String age;
    private String gender;
    private String category;
    private String status;

    

    public Playerprofilemodel(String name, String age, String gender, String category, String status) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.category = category;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}