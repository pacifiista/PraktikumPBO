package id.ac.polinema.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
   private String accountNumber;
   private Customer owner;
   private double balance;
   // Tambahan untuk riwayat transaksi
   private List<Transaction> history = new ArrayList<>();
   

   public Account(String accountNumber, Customer owner, double balance) {
      this.accountNumber = accountNumber;
      this.owner = owner;
      this.balance = balance;
   }

   // tambahkan getter owner
   public Customer getOwner(){
      return owner;
   }

   public String getAccountNumber () {
      return accountNumber;
   }

   public double getBalance () {
      return balance;

   }

   public List<Transaction> getHistory() {
      return history;
   }

   public boolean deposit(double amount) {
      if (amount <= 0) {
         return false;
      }
      balance += amount;
      history.add(new Transaction(TransactionType.DEPOSIT, amount));
      return true;
   }
   public boolean deposit(double amount, String note) {
      if (!deposit(amount)) {
         return false;
      }
      System.out.println(accountNumber + " deposit note: " + note);
      return true;
   }

   // ubah agar dapat melempar exception canWithdraw()
   public void withdraw(double amount) throws InsufficientBalanceException {
      if (!canWithdraw(amount)) {
         throw new InsufficientBalanceException(
            accountNumber+ " : Insufficient balance for a withdrawal of " + amount
         );
      }
      balance -= amount;
      history.add(new Transaction(TransactionType.WITHDRAW, amount));
   }

   protected boolean canWithdraw(double amount) {
      return amount > 0 && amount <= balance;
   }
    public void printInfo () {
      System.out.println(accountNumber + " - " + owner.getName() + " - balance: " + balance);
   }

   public abstract double monthlyFee();
  

}