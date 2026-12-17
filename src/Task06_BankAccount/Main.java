package Task06_BankAccount;

public class Main {
    void main(){
        SavingsAccount bob = new SavingsAccount("Bob", 1000, 11.3);
        bob.showBalance();
        bob.addInterest();
        bob.showBalance();
        bob.addInterest();
    }
}
