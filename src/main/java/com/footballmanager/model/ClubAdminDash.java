package com.footballmanager.model;

public class ClubAdminDash {
    



    private String player;
    private String age;
    private String team;
    private String status;

    public ClubAdminDash(String player, String age, String team, String status) {

        this.player = player;
        this.age = age;
        this.team = team;
        this.status =status;
    }

    public String getPlayer() {
        return player;
    }

    public void setPlayer(String player) {
        this.player = player;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getTeam() {
        return team;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}