// model for playerdashboard.java
package com.footballmanager.model;

public class PlayerDashboardModel {

    private String name;
    private String age;
    private String gender;
    private String category;
    private String status;

    private String rating;
    private String fitness;
    private String goals;
    private String assists;


    public PlayerDashboardModel(
            String name,
            String age,
            String gender,
            String category,
            String status,
            String rating,
            String fitness,
            String goals,
            String assists) {

        this.name = name;
        this.age = age;
        this.gender = gender;
        this.category = category;
        this.status = status;

        this.rating = rating;
        this.fitness = fitness;
        this.goals = goals;
        this.assists = assists;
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


    public String getRating() {
        return rating;
    }


    public void setRating(String rating) {
        this.rating = rating;
    }


    public String getFitness() {
        return fitness;
    }


    public void setFitness(String fitness) {
        this.fitness = fitness;
    }


    public String getGoals() {
        return goals;
    }


    public void setGoals(String goals) {
        this.goals = goals;
    }


    public String getAssists() {
        return assists;
    }


    public void setAssists(String assists) {
        this.assists = assists;
    }

}