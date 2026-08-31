package com.footballmanager.model;

public class Member {
     private String player;
    private int age;
    private String gender;
    private String team;
    private String status;
    private String action;

    public Member(
            String player,
            int age,
            String gender,
            String team,
            String status,
            String action
    ) {

        this.player = player;
        this.age = age;
        this.gender = gender;
        this.team = team;
        this.status = status;
        this.action = action;

    }

    public String getPlayer() {

        return player;

    }

    public int getAge() {

        return age;

    }

    public String getGender() {

        return gender;

    }

    public String getTeam() {

        return team;

    }

    public String getStatus() {

        return status;

    }

    public String getAction() {

        return action;

    }
    
}
