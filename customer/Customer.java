package banking.customer;
public class Customer {

    private String name;
    private long phoneNo;
    private int age;

   public Customer(String name,long phoneNo,int age)
    {
    this.name=name;
    this.phoneNo=phoneNo;
    this.age=age;
    }

    public String getName()
    {
        return this.name;
    }

    public long getPhoneNo() {
        return this.phoneNo;
    }

    public int getAge()
    {
        return this.age;
    }

    public String toString()
    {
      return "Customer = [name:"+name+", phoneNo:"+phoneNo+", Age:"+age+"]";
    }
}
