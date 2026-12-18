package Task06_BankAccount.account;

public class SavingsAccount extends BankAccount {
    public SavingsAccount(String owner, double balance, double interestRate){
        super(owner, balance);
        if (interestRate < 0) {
            throw new IllegalArgumentException("Процентная ставка не может быть отрицательной");
        }
        this.interestRate = interestRate;
    }
    private double interestRate;
    public void addInterest(){
        deposit(getBalance() * (interestRate / 100.0));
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
