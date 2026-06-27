package com.russel.bank.repository;
import com.russel.bank.entity.Transaction;
import com.russel.bank.entity.User;
import com.russel.bank.service.UserService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class UserRepository {
    private static Set<User> USERS = new HashSet<>();
    private static List<Transaction> transactions = new ArrayList<>();

    static {  // to initlase the members called only ones and of both constructor & static block is present then static block is called first

        User user1 = new User("admin", "admin", "9172534821", "admin", 0.0);
        User user2 = new User("user2", "user2", "9172594821", "user", 1000.0);
        User user3 = new User("user3", "user3", "9172444821", "user", 2000.0);


        // adding in USERS obj
        USERS.add(user1);
        USERS.add(user2);
        USERS.add(user3);
    }
    public boolean transferAmount(String userId, String payeeId, Double amount){
        boolean isDebited = debit(userId, amount, payeeId);
        boolean isCredited = credit(payeeId, amount, userId);
        return isCredited && isDebited;
    }
    public boolean debit(String userId, Double amount, String payeeId){
        User user = getUser(userId);
        Double accountBalance = user.getAccountBalance();

        USERS.remove(user);

        Double finalAmount = accountBalance - amount;
        user.setAccountBalance(finalAmount);

        Transaction transaction = new Transaction(LocalDate.now(), payeeId, amount, "debit", accountBalance, finalAmount, userId);
        transactions.add(transaction);
        System.out.println(transaction);
        return USERS.add(user);
    }
    public boolean credit(String payeeId, Double amount, String userId){
        User user = getUser(payeeId);
        Double accountBalance = user.getAccountBalance();
        USERS.remove(user);

        Double finalAmount = accountBalance + amount;
        user.setAccountBalance(finalAmount);

        Transaction transaction = new Transaction(LocalDate.now(), userId, amount, "credit", accountBalance, finalAmount, payeeId);
        transactions.add(transaction);
        System.out.println(transaction);
        return USERS.add(user);
    }
    public User getUser(String userId){
         List<User> result = USERS.stream().filter(user -> user.getUsername().equals(userId)).collect(Collectors.toList());
         if(!result.isEmpty()) return result.get(0);
         else return null;
    }
    public Double checkBankBalance(String userId){
         // to filter out the users from USERS use the stream
        List<User> result =  USERS.stream().filter(user ->user.getUsername().equals(userId)).collect(Collectors.toList());

        if(!result.isEmpty()) return result.get(0).getAccountBalance();
        else return null;
    }

    public void printUsers(){
        System.out.println(USERS);
    }
    public User login(String username, String password){
                                 // lamda fun
       List<User> finalList =  USERS.stream()
               .filter(User -> User.getUsername().equals(username) && User.getPassword().equals(password))
               .collect(Collectors.toList());
       if(!finalList.isEmpty()){
           return finalList.get(0);
       }else{
           return null;
       }

    }
    public boolean addNewCustomer(String username, String password, String contact ){
        User user = new User(username, password, contact, "user",  500 );
        return USERS.add(user);  // add methods return boolan val
    }

}
