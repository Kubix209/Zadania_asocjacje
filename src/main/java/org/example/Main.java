package org.example;

public class Main {
    public static void main(String[] args) {

        //ZADANIE 1
        //Stwórz system graczy i drużyn w grze sieciowej.

        //Klasa Team:
        //nazwa drużyny
        //region

        //Klasa Player:
        //nick
        //poziom doświadczenia

        //Wymagania:
        //Każdy gracz może należeć do drużyny.
        //Wyświetl wszystkie informacje o graczu.
        //Jeżeli gracz należy do drużyny, wyświetl również jej dane.
        //Utwórz minimum 3 graczy i 2 drużyny.

        Team czerwoni = new Team("czerwoni", "Legnica");
        Team niebiescy = new Team("niebiescy", "Katowice");

        Player p1 = new Player("Kubix", 10);
        Player p2 = new Player("Jakubek", 50, czerwoni);
        Player p3 = new Player("Kubix", 100, niebiescy);

        System.out.println(p1);
        System.out.println();
        System.out.println(p2);
        System.out.println();
        System.out.println(p3);
        System.out.println();
        //ZADANIE 2
        //Stwórz system bohaterów RPG.
        //Każdy bohater posiada:
        //nazwę

        //zestaw statystyk:
        //siła
        //zręczność
        //inteligencja

        //Wymagania:
        //Dane statystyk powinny być przechowywane w osobnym obiekcie.
        //Utwórz kilku bohaterów z różnymi statystykami.
        //Dodaj metodę wyświetlającą wszystkie informacje o bohaterze.

        Stats wojownikStatystyki = new Stats(100, 50, 10);
        Stats ninjaStatystyki = new Stats(50, 100, 10);
        Stats szamanStatstyki = new Stats(10, 50, 100);

        RpgStatsHero wojownik = new RpgStatsHero("Wojo", wojownikStatystyki);
        RpgStatsHero ninja = new RpgStatsHero("Ninja", ninjaStatystyki);
        RpgStatsHero szaman = new RpgStatsHero("Szaman", szamanStatstyki);

        System.out.println("ZADANIE 2");
        System.out.println();
        System.out.println(wojownik);
        System.out.println();
        System.out.println(ninja);
        System.out.println();
        System.out.println(szaman);
        System.out.println();

        //ZADANIE 3
        //Stwórz klasę Account reprezentującą konto gracza.

        //Konto posiada:
        //login
        //email

        //Niektórzy gracze podają również:
        //numer telefonu

        //Wymagania:
        //Powinno być możliwe utworzenie konta zarówno z numerem telefonu,
        //jak i bez niego.
        //Dodaj metodę wyświetlającą dane konta.
        //Jeśli numer telefonu nie został podany, wyświetl odpowiedni komunikat.

        Account a1 = new Account("login1", "email@xd.pl");
        Account a2 = new Account("login2", "email@xd.pl", "123456789");

        System.out.println("ZADANIE 3");
        System.out.println();
        System.out.println(a1);
        System.out.println();
        System.out.println(a2);
        System.out.println();

        //ZADANIE 4
        //Stwórz klasę Hero.

        //Bohater posiada:
        //imię
        //nazwisko

        //Wymagania:
        //Dodaj możliwość pobrania pełnej nazwy bohatera w postaci:

        //   Arthas Menethil

        //Nie przechowuj pełnej nazwy jako osobnego pola.
        //Utwórz kilku bohaterów i wyświetl ich pełne nazwy.

        Hero h1 = new Hero("Arthas", "Menethil");
        Hero h2 = new Hero("Ostra", "Bania");
        Hero h3 = new Hero("Jakub", "Jakubek");

        System.out.println("ZADANIE 4");
        System.out.println();
        System.out.println(h1.getFullName());
        System.out.println();
        System.out.println(h2.getFullName());
        System.out.println();
        System.out.println(h3.getFullName());
        System.out.println();

        //ZADANIE 5
        //Stwórz klasę Weapon.

        //Broń posiada:
        //nazwę
        //obrażenia
        //rzadkość

        //Wymagania:
        //Powinno być możliwe utworzenie broni:
        //tylko z nazwą,
        //z nazwą i obrażeniami,
        //z kompletem danych.

        //Jeśli nie podano obrażeń:
        //ustaw wartość 10.
        //
        //Jeśli nie podano rzadkości:
        //ustaw wartość "Common".

        //Utwórz kilka różnych broni i wyświetl ich dane.

        Weapon sword = new Weapon("mieczyk");
        Weapon spear = new Weapon("wlocznia", 50);
        Weapon dagger = new Weapon("sztylet", 55, "epic");

        System.out.println("ZADANIE 5");
        System.out.println();
        System.out.println(sword);
        System.out.println();
        System.out.println(spear);
        System.out.println();
        System.out.println(dagger);






    }
}