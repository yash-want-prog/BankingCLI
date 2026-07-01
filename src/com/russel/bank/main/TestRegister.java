package com.russel.bank.main;

import com.russel.bank.repository.UserRepositoryDB;

public class TestRegister {

    public static void main(String[] args) {

        UserRepositoryDB repo = new UserRepositoryDB();

        boolean added = repo.addNewCustomer(
                "yash",
                "1234",
                "9999999999"
        );

        System.out.println("User Added: " + added);
    }
}