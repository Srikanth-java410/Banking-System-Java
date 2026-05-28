package banking.accounts;

import banking.customer.Customer;

public class CurrentAccount extends Account{
    private int overdraftAmt;
    private Customer customer;
    public  CurrentAccount(long accountNo, double balance,int pin, int overdraftAmt ,Customer customer)
    {
        super(accountNo,balance,pin,customer);
        this.overdraftAmt=overdraftAmt;
        this.customer=customer;
    }
    @Override
    public void withdraw(double amount)
    {
      if(overdraftAmt+getBalance()>=amount)
      {
          setBalance(getBalance()-amount);
          System.out.println("Amount "+amount+" withdrawn successfully");
      }
    }
    @Override
    public double checkBalance()
    {
        return getBalance();
    }
    @Override
    public String getCustomerDetails() {
        return "Name: "+customer.getName()+", phoneNo: "+customer.getPhoneNo()+", age: "+customer.getAge();
    }
}
