package com.myQUOTA.bank.repository;

import com.myQUOTA.bank.database.DBConnection;
import com.myQUOTA.bank.entity.Transaction;
import com.myQUOTA.bank.entity.User;

import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.*;
public class UserRepositoryDB {
    public boolean addNewCustomer(String username, String password, String contact) {

        String sql = """
            INSERT INTO users
            (username,password,contact_number,role,account_balance)
            VALUES (?,?,?,?,?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, contact);
            ps.setString(4, "user");
            ps.setDouble(5, 500);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public User login(String username, String password) {

        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("contact_number"),
                        rs.getString("role"),
                        rs.getDouble("account_balance")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    public Double checkBankBalance(String username) {

        String sql = "SELECT account_balance FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("account_balance");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    public User getUser(String username) {

        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new User(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("contact_number"),
                        rs.getString("role"),
                        rs.getDouble("account_balance")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    public boolean credit(String username, Double amount, String transactionId) {

        User user = getUser(username);

        if (user == null) {
            return false;
        }

        double initialBalance = user.getAccountBalance();
        double finalBalance = initialBalance + amount;

        String sql = "UPDATE users SET account_balance = ? WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, finalBalance);
            ps.setString(2, username);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Transaction transaction = new Transaction(
                        LocalDate.now(),
                        transactionId,
                        amount,
                        "credit",
                        initialBalance,
                        finalBalance,
                        username
                );

                saveTransaction(transaction);

                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    private void saveTransaction(Transaction transaction) {

        String sql = """
            INSERT INTO transactions
            (transaction_id,
             transaction_date,
             transaction_amount,
             transaction_type,
             initial_balance,
             final_balance,
             transaction_performed_by)
            VALUES (?,?,?,?,?,?,?)
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, transaction.getTransactionId());
            ps.setDate(2, Date.valueOf(transaction.getTransactionDate()));
            ps.setDouble(3, transaction.getTransactionAmount());
            ps.setString(4, transaction.getTransactionType());
            ps.setDouble(5, transaction.getInitialBalance());
            ps.setDouble(6, transaction.getFinalBalance());
            ps.setString(7, transaction.getTransactionPerformedBy());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public boolean debit(String username, Double amount, String transactionId) {

        User user = getUser(username);

        if (user == null) {
            return false;
        }

        double initialBalance = user.getAccountBalance();

        if (initialBalance < amount) {
            System.out.println("Insufficient Balance!");
            return false;
        }

        double finalBalance = initialBalance - amount;

        String sql = "UPDATE users SET account_balance = ? WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, finalBalance);
            ps.setString(2, username);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                Transaction transaction = new Transaction(
                        LocalDate.now(),
                        transactionId,
                        amount,
                        "debit",
                        initialBalance,
                        finalBalance,
                        username
                );

                saveTransaction(transaction);

                return true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    public boolean transferAmount(String sender,
                                  String receiver,
                                  Double amount) {

        boolean debited = debit(sender, amount, receiver);

        if (!debited) {
            return false;
        }

        boolean credited = credit(receiver, amount, sender);

        return credited;
    }
    public void printTransactions(String username) {

        String sql = """
            SELECT *
            FROM transactions
            WHERE transaction_performed_by = ?
            ORDER BY transaction_date DESC
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            System.out.println("------------------------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getDate("transaction_date") +
                                " | " +
                                rs.getString("transaction_id") +
                                " | " +
                                rs.getDouble("transaction_amount") +
                                " | " +
                                rs.getString("transaction_type") +
                                " | " +
                                rs.getDouble("initial_balance") +
                                " | " +
                                rs.getDouble("final_balance")
                );
            }

            System.out.println("------------------------------------------------------------");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void printUsers() {

        String sql = "SELECT * FROM users";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User user = new User(
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("contact_number"),
                        rs.getString("role"),
                        rs.getDouble("account_balance")
                );

                System.out.println(user);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void raiseChequeBookRequest(String username) {

        String sql = """
            INSERT INTO cheque_book_requests(username, approved)
            VALUES (?, FALSE)
            ON CONFLICT (username)
            DO UPDATE SET approved = FALSE
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void approveChequeBookRequest(String username) {

        String sql = """
            UPDATE cheque_book_requests
            SET approved = TRUE
            WHERE username = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public Map<String, Boolean> getAllChequeBookRequest() {

        Map<String, Boolean> map = new HashMap<>();

        String sql = "SELECT * FROM cheque_book_requests";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                map.put(
                        rs.getString("username"),
                        rs.getBoolean("approved")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return map;
    }
    public List<String> getUserIdsForChequeBookRequest() {

        List<String> users = new ArrayList<>();

        String sql = """
            SELECT username
            FROM cheque_book_requests
            WHERE approved = FALSE
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                users.add(rs.getString("username"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return users;
    }
}
