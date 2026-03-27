class Bank{
    private String BankName;

    Bank(String BankName){
        this.BankName = BankName;
    }
    String getBankName(){
        return BankName;
    }
}
public class Main{
    public static void main(String[] args){
        Bank bank = new Bank("Logic Bank");
        System.out.println(bank.getBankName());


    }
}