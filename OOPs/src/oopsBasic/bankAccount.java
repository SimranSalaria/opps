package oopsBasic;

public class bankAccount {
    private int accountNum;
    private int accountBalance;
    private String name;
    private String emailId;
    private int phoneNum;

    public void setAccountNum(int accountNum) {
        this.accountNum = accountNum;
    }

    public void setPhoneNum(int phoneNum) {
        this.phoneNum = phoneNum;
    }

    public void setAccountBalance(int accountBalance) {
        this.accountBalance = accountBalance;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAccountNum() {
        return accountNum;
    }

    public String getName() {
        return name;
    }
    public int getAccountBalance(){
        return accountBalance;
    }
    public String getEmailId(){
        return emailId;
    }

    public int getPhoneNum() {
        return phoneNum;
    }

    public int depositingFund(int balance){
        System.out.println("Enter the account number: "+accountNum+
                " Enter name:"+name+ "Enter EmailId:"+emailId+
                " Present Balance:"+accountBalance+
                " After depositing: "+(accountBalance+balance));
        return accountBalance;
    }
    public int WithdrawingFund(int fund){
        System.out.println("Enter the account number: "+accountNum+
                " Enter name:"+name+ "Enter EmailId:"+emailId+
                " Present Balance:"+accountBalance);
        if(accountBalance-fund<0){
            System.out.println("you cannot withdrawn money");
        }
        else{
            accountBalance-=fund;
        }
        return accountBalance;
    }
}
