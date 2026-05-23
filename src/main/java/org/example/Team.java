package org.example;

public class Team {

    private String name;
    private String region;

    public Team(String name, String region) {
        this.name = name;
        this.region = region;
    }

    @Override
    public String toString() {
        return "Drużyna : " + name + "\n" +
                "Region : " + region;
    }


}
