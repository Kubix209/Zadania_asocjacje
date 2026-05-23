package org.example;

public class Player {

    private String nickName;
    private int level;
    private Team team;

    public Player(String nickName, int level) {
        this.nickName = nickName;
        this.level = level;
    }

    public Player(String nickName, int level, Team team) {
        this.nickName = nickName;
        this.level = level;
        this.team = team;
    }

    @Override
    public String toString() {
        String teamInfo;
        if (team == null) {
            teamInfo = "Drużyna : brak";
        } else {
            teamInfo = team.toString();
        }
        return "Nazwa : " + nickName + "\n" +
                "Level : " + level + "\n" +
                teamInfo;
    }


}
