package org.example;

public class Weapon {

    private String name;
    private int damage;
    private String rarity;

    public Weapon(String name) {
        this.name = name;
        this.damage = 10;
        this.rarity = "Common";
    }

    public Weapon(String name, int damage) {
        this.name = name;
        this.damage = damage;
        this.rarity = "Common";
    }

    public Weapon(String name, int damage, String rarity) {
        this.name = name;
        this.damage = damage;
        this.rarity = rarity;
    }

    @Override
    public String toString() {
        return "Weapon{" +
                "name='" + name + '\'' +
                ", damage=" + damage +
                ", rarity='" + rarity + '\'' +
                '}';
    }
}
