package banking.services;

import banking.accounts.Account;

public class Bank {
    private Account[] accounts= new Account[100];
    private int count=1;

    public  void addAccounts(Account acc)
    {
        accounts[count]=acc;
      System.out.println("Account "+count+" added successfully");
      System.out.println(acc.getCustomerDetails());
      count++;
      System.out.println();
    }


    public String findAccount(long accountnumber) {
        for (int i = 1; i < count; i++) {
            if (accounts[i].getAccountNo() == accountnumber) {
                System.out.println();
                System.out.print("Account found \n");
                System.out.print("Account number: "+accountnumber+", ");
                return accounts[i].getCustomerDetails();
            }

        }
        return null;
    }
}