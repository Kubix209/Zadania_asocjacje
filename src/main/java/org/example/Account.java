package org.example;

public class Account {

    private String login;
    private String email;
    private String phoneNumber;

    public Account(String login, String email, String phoneNumber) {
        this.login = login;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public Account(String login, String email) {
        this.login = login;
        this.email = email;
    }

    @Override
    public String toString() {

        String phoneNumberInfo;

        if (phoneNumber == null) {
            phoneNumberInfo = "Telefon : brak";
        } else {
            phoneNumberInfo = "Telefon : " + phoneNumber;
        }
        return "Login : " + login + "\n" +
                "Email : " + email + "\n" +
                phoneNumberInfo;

    }

}
