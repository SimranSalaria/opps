package oopsBasic;

public class challengeBankAcc {
    public static void main(String[] args) {
        bankAccount bank=new bankAccount();
        bank.setAccountBalance(-1);
        bank.setAccountNum(399999933);
        bank.setName("Simran");
        bank.setEmailId("xyzuip@gmail.com");
        bank.setPhoneNum(1234567890);

       bank.setName("simi");
       System.out.println(bank.getName());

       System.out.println(bank.depositingFund(500));
       System.out.println(bank.WithdrawingFund(1000));

    }
}
