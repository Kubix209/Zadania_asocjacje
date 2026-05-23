package org.example;

public class RpgStatsHero {

    private String name;
    private Stats stat;

    public RpgStatsHero(String name, Stats stat) {
        this.name = name;
        this.stat = stat;
    }

    @Override
    public String toString() {

        String statsInfo;

        if (stat == null) {
            statsInfo = "Brak statystyki";
        } else {
            statsInfo = stat.toString();
        }

        return "Nazwa : " + name + "\n" +
                statsInfo;
    }
}
