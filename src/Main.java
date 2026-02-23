
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import exception.AccountNotFoundException;
import exception.DuplicateAccountException;
import model.Account;
import services.Bank;
import transaction.TransactionTask;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        try {
            bank.createAccount(101, "Prince", 5000);
            bank.createAccount(102, "Rahul", 18000);
            bank.createAccount(103, "Harsh", 10000);
        }catch (DuplicateAccountException e){
            System.out.println(e.getMessage());
        }
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Account Number:");
        int accNo = sc.nextInt();

        Account account;
        try{
            account = bank.getAccount(accNo);
        }catch (AccountNotFoundException e){
            System.out.println(e.getMessage());
            sc.close();
            return;

        }

        if(account==null){
            System.out.println("Account not found!");
            return;
        }

        Thread atmThread =  new Thread(
                new TransactionTask(account,"withdraw",6000),
                "ATM-Thread");
        Thread mobileThread =  new Thread(
                new TransactionTask(account,"withdraw",2500),
                "Mobile-Thread");
        Thread netBankingThread =  new Thread(
                new TransactionTask(account,"deposit",2000),
                "NetBanking-Thread");

        mobileThread.start();
        atmThread.start();
        netBankingThread.start();
        sc.close();





    }
}