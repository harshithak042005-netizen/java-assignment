public class BankAccount {
    private String accountNumber;
    private double balance;
    
    public BankAccount(String accNo, double b) {
        accountNumber = accNo;
        balance = b;
    }
    
    public void deposit(double amt) {
        balance = balance + amt;
        System.out.println("Money added. New balance: " + balance);
    }
    
    public void withdraw(double amt) {
        if (amt <= balance) {
            balance = balance - amt;
            System.out.println("Money taken. Remaining: " + balance);
        } else {
            System.out.println("Not enough money");
        }
    }
    
    public static void main(String[] args) {
        BankAccount myAcc = new BankAccount("12345", 1000);
        myAcc.deposit(500);
        myAcc.withdraw(200);
    }
}
