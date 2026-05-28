package banking.accounts;
import banking.customer.Customer;

public class SavingsAccount extends Account {

    private int minimumBalance;
    Customer customer;

    public SavingsAccount(long accountNo, double balance, int pin, int minimumBalance, Customer customer) {
        super(accountNo, balance, pin, customer);
        this.minimumBalance = minimumBalance;
        this.customer=customer;
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount >= minimumBalance) {
            setBalance(getBalance() - amount);
            System.out.println("Amount " + amount + " withdrawn successfully");
        } else {
            System.out.println("Insufficient Balance\n minimum balance must be " + minimumBalance);
        }
    }

    @Override
    public double checkBalance() {
        return getBalance();
    }
  @Override
    public String getCustomerDetails() {
        return "Name: "+customer.getName()+", phoneNo: "+customer.getPhoneNo()+", age: "+customer.getAge();
    }

}
