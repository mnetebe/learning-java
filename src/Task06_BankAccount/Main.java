package Task06_BankAccount;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args){
        ArrayList<BankAccount> accounts = new ArrayList<>(); // полиморфизм
        accounts.add(new SavingsAccount("Bob", 150000.0, 9.0f));
        accounts.add(new CreditAccount("Bob", 60000.0));
        for (BankAccount el : accounts){
            el.showBalance();
            el.addInterest();
            el.showBalance();
        }

    }
}
