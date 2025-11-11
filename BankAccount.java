public class BankAccount {
    int accountNumber;
    double balance;

    public BankAccount (int accountNumber,double balance){
        this.accountNumber=accountNumber;
        this.balance=balance;

    }
    public double deposit(double amount) {
        balance+=amount;
        return balance;
    }
    public double withdraw(double amount){
        if(amount<=balance) {
            balance -= amount;
        }else {
            System.out.println("Insufficient funds");
        }
            return balance;
        }
        public void displayBalance(){
         System.out.println("Balance is "+balance);

        }
public static void main (String[]args){
        BankAccount account=new BankAccount (1,300);
        account.withdraw(500);
        account.displayBalance();



}
}
