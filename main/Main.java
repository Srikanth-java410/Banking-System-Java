package banking.main;
import banking.accounts.Account;
import banking.accounts.CurrentAccount;
import banking.accounts.SavingsAccount;
import banking.customer.Customer;
import banking.services.Bank;

import java.util.Scanner;

public class Main {
    public static void main(String args[]) {
        Customer cust=new Customer("Srikanth",857,19);

       Customer customer=new Customer("Sathwik",87484,87383);

        Account acc=new CurrentAccount(223,2322,2323,2323,cust);

       Account ac=new SavingsAccount(2654,72347,848,925,customer);

        Bank bank=new Bank();

        bank.addAccounts(acc);

        bank.addAccounts(ac);

        System.out.println(bank.findAccount(223));
        
        System.out.println(bank.findAccount(2654));



    }}
//        Scanner sc=new Scanner(System.in);
//        int choice;
//        do{
//
//            System.out.println("Enter your choice");
//            System.out.println("1.Savings Account");
//            System.out.println("2.Current Account");
//            System.out.println("3.Exit");
//            choice=sc.nextInt();
//            String insideChoice;
//
//            switch (choice)
//            {
//
//                case 1:
//                       System.out.println("Enter your pin");
//                       int savingspin=sc.nextInt();
//                       sc.nextLine();
//                          if(savingspin!=savings.getPin())
//                            {
//                           System.out.println("Invalid Pin");
//                           break;
//                            }
//                        do
//                           {
//                               System.out.println("Enter your choice");
//                               System.out.println("i.Check Balance");
//                               System.out.println("ii.Withdraw");
//                               System.out.println("iii.Customer Details");
//                               System.out.println("iv.Back");
//                            insideChoice =sc.nextLine();
//                               switch (insideChoice)
//                               {
//                                   case "i":System.out.println(savings.checkBalance());
//                                       break;
//                                   case "ii":
//                                       System.out.println("Enter Amount to Withdraw");
//                                       double amount=sc.nextDouble();
//                                       sc.nextLine();
//                                       current.withdraw(amount);
//                                       break;
//                                   case "iii":
//                                       savings.getCustomerDetails();
//                                       break;
//                                   case "iv":break;
//                                   default:
//                                       System.out.println("Invalid input");
//                                       break;
//                               }
//                          }
//
//                        while (!insideChoice.equals("iv"));
//                 break;
//                case 2:
//                        System.out.println("Enter your pin");
//                        int currentpin=sc.nextInt();
//                        sc.nextLine();
//                           if(currentpin!=current.getPin())
//                            {
//                             System.out.println("Invalid Pin");
//                              break;
//                            }
//                        do{
//                          System.out.println("Enter your choice");
//                          System.out.println("i.Check Balance");
//                          System.out.println("ii.Withdraw");
//                          System.out.println("iii.Customer Details");
//                          System.out.println("iv.Back");
//                          insideChoice=sc.nextLine();
//                          switch (insideChoice)
//                          {
//                              case "i":System.out.println(current.checkBalance());
//                                       break;
//                              case "ii":
//                                  System.out.println("Enter Amount to Withdraw");
//                                  double amount=sc.nextDouble();
//                                  sc.nextLine();
//                                  current.withdraw(amount);
//                                  break;
//                              case "iii":
//                                  current.getCustomerDetails();
//                                  break;
//                              case "iv":break;
//                              default:
//                                  System.out.println("Invalid input");
//                                  break;
//                         }
//
//                        }
//                        while (!insideChoice.equals("iv"));
//                        break;
//                case 3:
//                    System.out.println("Terminating...\n ThankYou");
//                    return;
//                default:
//                    System.out.println("Invalid Input");
//                    break;
//
//
//            }
//        }
//        while (choice!=3);
//}}
