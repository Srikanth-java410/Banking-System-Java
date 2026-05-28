package banking.accounts;
import banking.customer.Customer;
public abstract class Account {
    private long accountNo;
    private double balance;
    private int pin;
    private Customer customer;

    public Account(long accountNo, double balance, int pin, Customer customer) {
        this.balance = balance;
        this.accountNo = accountNo;
        this.pin = pin;
        this.customer = customer;
    }

    public abstract double checkBalance();

    public void setBalance(double balance) {
        this.balance = balance;

    }

    public long getAccountNo() {
        return accountNo;
    }

    public double getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }

    public abstract void withdraw(double amount);

    public String getCustomerDetails() {
        return "Name: "+customer.getName()+", phoneNo: "+customer.getPhoneNo()+", age: "+customer.getAge();
    }
}
