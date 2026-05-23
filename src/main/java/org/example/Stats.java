package org.example;

public class Stats {

    private int siła;
    private int zręczność;
    private int inteligencja;

    public Stats(int siła, int zręczność, int inteligencja) {
        this.siła = siła;
        this.zręczność = zręczność;
        this.inteligencja = inteligencja;
    }

    @Override
    public String toString() {
        return "Statystyki :" + "\n" +
                "Siła : " + siła + "\n" +
                "Zręczność : " + zręczność + "\n" +
                "Inteligencja : " + inteligencja;
    }


}
