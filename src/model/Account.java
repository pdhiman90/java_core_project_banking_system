package model;

import exception.InsufficientBalanceException;

public class Account {
    private int accountNumber;
    private String holderName;
    private double balance;

    public Account(int accountNumber,String holderName,double balance){
        this.accountNumber=accountNumber;
        this.holderName=holderName;
        this.balance = balance;
    }
    public synchronized void deposite(double amount){
        if(amount<=0){
            System.out.println("Invalid Deposite Amount");
            return;
        }
        balance+=amount;
        System.out.println(Thread.currentThread().getName()
                +" deposited : "+amount + "| balance:"+ balance);
    }
    public synchronized void withdraw(double amount) throws InsufficientBalanceException
    {
        if(amount<=0){
            throw new InsufficientBalanceException("Insufficient balance! Current balance: " + balance);
        }
        if(amount>balance){
            System.out.println(Thread.currentThread().getName()
                    + " -> Insufficient Balance!");
            return;
        }
        balance-=amount;
        System.out.println(Thread.currentThread().getName()
                + " withdrawn: " + amount
                + " | Balance: " + balance);

}

double getBalance(){
        return balance;
}
}
