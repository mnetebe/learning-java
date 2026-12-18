package Task06_BankAccount.account;

public class CreditAccount extends BankAccount {
    public CreditAccount(String owner, double balance){
        super(owner, balance);
    }
    private double interestRate = 2.0;

    public void addInterest(){ // абстрактный метод
        deposit(getBalance() * (interestRate / 100.0));
        interestRate += 0.3;
    }

    @Override
    public void showBalance(){
        super.showBalance();
        System.out.println("Interest rate: " + interestRate);
    }
    public double getInterestRate(){
        return interestRate;
    }
}
