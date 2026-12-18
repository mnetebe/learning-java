package Task06_BankAccount.account;

public abstract class BankAccount { // абстрактный метод
    public BankAccount(String owner, double balance){
        if (balance < 0) {
            throw new IllegalArgumentException("Начальный баланс не может быть отрицательным");
        }
        this.owner = owner;
        this.balance = balance;
    }
    private String owner;
    private double balance;

    public void deposit(double amount){
        if (amount > 0) balance += amount;
        else System.out.println("Введите положительное число");
    }
    public void withdraw(double amount){
        if (balance >= amount && amount > 0) balance -= amount;
        else if (amount <= 0) System.out.println("Введите положительное число");
        else System.out.println("Недостаточно средств");
    }
    public abstract void addInterest(); // абстрактный метод
    public void showBalance(){
        System.out.println("Name: " + owner + ".\nBalance: " + balance);
    }
    public double getBalance() {
        return balance;
    }

}
