package com.oibsip.atm;

public class Main {

    public static void main(String[] args) {

        Bank bank = new Bank();

        Account account1 =
                new Account("user101", 1234, 10000);

        Account account2 =
                new Account("user102", 5678, 15000);

        Account account3 =
                new Account("user103", 9876, 20000);

        bank.addAccount(account1);
        bank.addAccount(account2);
        bank.addAccount(account3);

        ATM atm = new ATM(bank);

        atm.start();
    }
    
}