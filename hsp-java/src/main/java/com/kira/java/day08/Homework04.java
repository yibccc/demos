package com.kira.java.day08;

/**
 * @author Kira
 * @create 2025-08-30 13:15
 */
public class Homework04 {

    // (1)在上面类的基础上扩展新类CheckingAccount
    //对每次存款和取款都收取1美元的手续费
    //(2)扩展前一个练习的BankAccount类，新类SavingsAccount每个月都有利息产生
    //(earnMonthlyInterest方法被调用)，并且有每月三
    //次免手续费的存款回或取款。在earnMonthlyInterest
    //方法中重置交易计数
    //(3)体会重写的好处

    public static void main(String[] args) {
        BankAccount checkingAccount = new CheckingAccount(1000);
        checkingAccount.deposit(100);
        System.out.println(checkingAccount.getBalance());

    }
}

class CheckingAccount extends BankAccount{

    public CheckingAccount(double initialBalance) {
        super(initialBalance);
    }

    @Override
    public void deposit(double amount) {
        super.deposit(amount-1);
    }

    @Override
    public void withdraw(double amount) {
        super.withdraw(amount-1);
    }
}

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}

