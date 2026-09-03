package com.footballmanager.model;

public class Playermodel {
     private String player;
    private String username;
    private String email;
    private String firebaseUid;
     private String age;
     private String gender;
     private String team;
     private String clubName;
     private String status;
     private String action;
    private String requestStatus;
    private String membershipType;
    private String membershipStartDate;
    private String membershipEndDate;
    private String membershipStatus;

    public Playermodel() {
    }

    public  Playermodel(String player, String age,String gender,String team,String status,String action){
        this.player=player;
        this.username=player;
        this.age=age;
        this.gender=gender;
        this.team=team;
        this.clubName = "";
        this.status=status;
        this.action=action;
        this.requestStatus="No Request";
     }

    public Playermodel(String username, String email, String firebaseUid) {
            this.player = username;
            this.username = username;
            this.email = email;
        this.firebaseUid = firebaseUid;
            this.team = "";
            this.clubName = "";
            this.status = "Pending";
            this.requestStatus = "Pending";
      }

      public String getUsername() { return username; }
      public void setUsername(String username) { this.username = username; }

      public String getEmail() { return email; }
      public void setEmail(String email) { this.email = email; }

    public String getFirebaseUid() { return firebaseUid; }
    public void setFirebaseUid(String firebaseUid) { this.firebaseUid = firebaseUid; }

      public String getRequestStatus() { return requestStatus; }
      public void setRequestStatus(String requestStatus) { this.requestStatus = requestStatus; }
      public String getMembershipType() { return membershipType; }
      public void setMembershipType(String membershipType) { this.membershipType = membershipType; }
      public String getMembershipStartDate() { return membershipStartDate; }
      public void setMembershipStartDate(String membershipStartDate) { this.membershipStartDate = membershipStartDate; }
      public String getMembershipEndDate() { return membershipEndDate; }
      public void setMembershipEndDate(String membershipEndDate) { this.membershipEndDate = membershipEndDate; }
      public String getMembershipStatus() { return membershipStatus; }
      public void setMembershipStatus(String membershipStatus) { this.membershipStatus = membershipStatus; }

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

     public String getGender() {
         return gender;
     }

     public void setGender(String gender) {
         this.gender = gender;
     }

     public String getTeam() {
         return team;
     }

     public void setTeam(String team) {
         this.team = team;
     }

     public String getClubName() {
         return clubName;
     }

     public void setClubName(String clubName) {
         this.clubName = clubName;
     }

     public String getStatus() {
         return status;
     }

     public void setStatus(String status) {
         this.status = status;
     }

     public String getAction() {
         return action;
     }

     public void setAction(String action) {
         this.action = action;
     }
     


    
  


    }
