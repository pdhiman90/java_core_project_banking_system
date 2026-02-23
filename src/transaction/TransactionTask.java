package transaction;

import exception.InsufficientBalanceException;
import exception.InvalidTransactionTypeException;
import model.Account;

import java.security.PrivateKey;

public class TransactionTask implements Runnable {
    private Account account;
    private String transactionType;
    private double amount;

    public TransactionTask(Account account,String transactionType,double amount)
    {
        this.account=account;
        this.transactionType=transactionType;
        this.amount=amount;
    }
    @Override
    public void run() {
        try {
            if (transactionType.equalsIgnoreCase("deposit")) {
                account.deposite(amount);
            } else if (transactionType.equalsIgnoreCase("withdraw")) {
                account.withdraw(amount);
            } else {
                throw new InvalidTransactionTypeException("Invalid transaction type: " + transactionType);
            }
        }catch (InsufficientBalanceException | InvalidTransactionTypeException e){
            System.out.println(Thread.currentThread().getName() + " -> " + e.getMessage());
        }
    }
}
