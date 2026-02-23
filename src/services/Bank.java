package services;

import exception.AccountNotFoundException;
import exception.DuplicateAccountException;
import model.Account;
import java.util.HashMap;
import java.util.Map;
public class Bank {
    private Map<Integer,Account> accounts = new HashMap<>();
    public void createAccount(int accountNumber,String holderName,double initialBalanace)
    throws DuplicateAccountException {
        if(accounts.containsKey(accountNumber)){
            throw new DuplicateAccountException("Account already exists with : " +accountNumber);
        }
        Account account = new Account(accountNumber,holderName,initialBalanace);
//dependancy injected
        accounts.put(accountNumber,account);
        System.out.println("Account created successfully for " + holderName);
    }


//    Fetch Account
    public Account getAccount(int accountNumber) throws AccountNotFoundException
    {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException("Account " + accountNumber + " not found!");
        }
        return account;
    }
}
