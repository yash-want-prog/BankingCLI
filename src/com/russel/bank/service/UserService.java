package com.russel.bank.service;

import com.russel.bank.entity.User;
import com.russel.bank.repository.UserRepository;

import java.util.List;
import java.util.Map;

public class UserService {

    private UserRepository userRepository = new UserRepository();
    public void printUsers(){
        userRepository.printUsers();
    }
    public User login(String username, String password){
             return userRepository.login(username, password);
    }

    public boolean addNewCustomer(String username, String password, String contectNumber ){
return userRepository.addNewCustomer(username, password, contectNumber);        // from repo it return bool so make this method also bool
    }
    public Double checkBankBalance(String userId){
       return userRepository.checkBankBalance(userId);
    }
    public User getUser(String userId){
        return userRepository.getUser(userId);
    }
    public boolean transferAmount(String userId, String payeeId, Double amount){
        return userRepository.transferAmount(userId, payeeId, amount);
    }
    public void printTransactions(String userId){
        userRepository.printTransactions(userId);
    }
    public void raiseChequeBookRequest(String userId){
        userRepository.raiseChequeBookRequest(userId);
    }
    public Map<String, Boolean> getAllChequeBookRequest(){
      return userRepository.getAllChequeBookRequest();
    }
    public List<String> getUserIdsForChequeBookRequest(){
              return userRepository.getUserIdsForChequeBookRequest();
    }
    public void approveChequeBookRequest(String userId){
           userRepository.approveChequeBookRequest(userId);
    }
}
