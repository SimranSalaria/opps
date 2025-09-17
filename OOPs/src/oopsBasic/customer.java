package oopsBasic;

public class customer {
    private String name;
    private double creditLimit;
    private String emailAddress;

    public String getName() {
        return name;
    }
    public double getCreditLimit(){
        return creditLimit;
    }
    public String getEmailAddress(){
        return emailAddress;
    }
    customer(String name,double creditLimit,String emailAddress){
        this.name=name;
        this.creditLimit=creditLimit;
        this.emailAddress=emailAddress;
    }
    void show(){
        System.out.println(name);
        System.out.println(creditLimit);
        System.out.println(emailAddress);
    }
    customer(){
        this("simi",4500.5,"xyz@gamil.com");
        System.out.println("no parametrized constructor");
    }
    customer(String name,String emailAddress){
        this(name,600.67,emailAddress);
        System.out.println("3rd constructor");
    }


}
