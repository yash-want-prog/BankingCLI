package com.russel.bank.main;
import com.russel.bank.entity.User;
import com.russel.bank.service.UserService;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
public class Main {
    private static Scanner scanner= new Scanner(System.in);
    static Main  main = new Main();
    static UserService userService =  new UserService();
    public static void main(String[] args) {
        // creating obj of user service
      /// to run app in the loop
        while(true) {
            System.out.println("Enter your username");
            String username = scanner.next();

            System.out.println("Enter your password");
            String password = scanner.next();

            System.out.println("Username= " + username + " password= " + password);

            User user = userService.login(username, password);
            if (user != null && user.getRole().equals("admin")) {
                main.initAdmin();
                System.out.println("You logged in successfully");
            } else if (user != null && user.getRole().equals("user")) {
                main.initCustomer(user);
            } else {
                System.out.println("login failed");
            }
        }

    }
    private void initAdmin(){
String userId = "";
        boolean flag = true;
        while(flag) {
            System.out.println("-----------ADMIN-------------");
            System.out.println("1. Exit/logout");
            System.out.println("2. create customer account");
            System.out.println("3. See all transaction by customer");
            System.out.println("4. Check account balance: ");
            System.out.println("5. Approve checkBook Request");
            int selectedoption = scanner.nextInt();

            switch (selectedoption) {
                case 1:
                    flag = false;
                    System.out.println("u have successfully logged out!");
                    break;
                case 2:
                    main.addNewCustomer();
                    break;
                case 3:
                    System.out.println("Enter the userId: ");
                    userId = scanner.next();
                    printTransactions(userId);
                    break;
                case 4:
                    System.out.println("Enter user id: ");
                    userId = scanner.next();
                    Double Amount = checkBankBalance(userId);
                    System.out.println("Account Balance of :"+ userId + " is" +  Amount);
                    break;
                case 5:
                    List<String> list = getUserIdsForChequeBookRequest();
                    System.out.println("Please select the userIds from below list");
                    System.out.println(list);
                    ///take ip
                     userId = scanner.next();
                    approveChequeBookRequest(userId);
                    System.out.println("Approved successfully....");
                    break;
                default:
                    System.out.println("invalid input");
            }
        }

    }
    private void approveChequeBookRequest(String userId){
            userService.approveChequeBookRequest(userId);
    }
    private void addNewCustomer(){
        System.out.println("enter username");
        String username = scanner.next();

        System.out.println("enter password");
        String password = scanner.next();

        System.out.println("enter contect number");
        String contact = scanner.next();

        // call user service which will call user repo and add user to user
       boolean  result =  userService.addNewCustomer(username, password, contact);
       if(result) System.out.println("Customer account is created .....");
       else System.out.println("account creation failed ..... ");
    }


    private void initCustomer(User user){
        boolean flag = true;
       while(flag){
           System.out.println("1. Exit/ logout");
           System.out.println("2. Check Balance");
           System.out.println("3. Transfer fund");
           System.out.println("4. See all Transactions");
           System.out.println("5. Raise checkBook request: ");

           int selectedoption = scanner.nextInt();
           switch (selectedoption) {
               case 1:
                   flag = false;
                   System.out.println("u have successfully logged out!");
                   break;
               case 2:
                   Double balance = main.checkBankBalance(user.getUsername());
                   if(balance != null) System.out.println("balance is " + balance);
                   else System.out.println("check your username");
                   break;
               case 3:
                main.transferFund(user);
                   break;
               case 4:
               main.printTransactions(user.getUsername());
                   break;
               case 5:
                    // logic if the requested thing is already requested for not

                   Map<String, Boolean> map = getAllChequeBookRequest();
                   if(map.containsKey(user.getUsername()) && map.get(user.getUsername())){
                       System.out.println("You have already raise the request... and it is already approved");
                   }
                   else if(map.containsKey(user.getUsername()) && !map.get(user.getUsername())){
                       System.out.println("You have already raise the request... and it is pending for approval");
                   } else{
                       raiseChequeBookRequest(user.getUsername());
                       System.out.println("Request Raised successFully");
                   }
                   break;
               default:
                   System.out.println("invalid input");
           }
       }
    }
    private Map<String, Boolean> getAllChequeBookRequest(){
          return userService.getAllChequeBookRequest();
    }
    private void raiseChequeBookRequest(String userId){
userService.raiseChequeBookRequest(userId);
    }
    private void printTransactions(String userId){
userService.printTransactions(userId);
    }

    private void transferFund(User userDetails){
        System.out.println("Enter payee account number: ");
        String payeeAccountId = scanner.next();

        User user = getUser(payeeAccountId);

        if(user != null) {
            System.out.println("Valid payee...");
            System.out.println("Enter amount to transfer");
            Double amount_to_pay = scanner.nextDouble();
             Double userAccountBalance =  checkBankBalance(userDetails.getUsername());
         /// check sufficient balance
           if(userAccountBalance >= amount_to_pay){
             boolean result = userService.transferAmount(userDetails.getUsername(), payeeAccountId, amount_to_pay);
             if(result){
                 System.out.println("Successfully transferred ");
             }else{
                 System.out.println("Transfer failed...");
             }
           }else {
               System.out.println(" Insufficient balance :( = " + userAccountBalance);
           }

        }
        else{
            System.out.println("Please valid payee account id/ username");
        }
    }
    // creating method to verify the account number
    private User getUser(String userId){
        return userService.getUser(userId);
    }
    private Double checkBankBalance(String userId){
        return userService.checkBankBalance(userId);
    }
    private List<String> getUserIdsForChequeBookRequest(){
          return  userService.getUserIdsForChequeBookRequest();
    }
}
