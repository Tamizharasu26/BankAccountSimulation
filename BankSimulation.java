import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Account{
    private String accno;
    private String name;
    private double balance;
    private List<String> transactionHistory;
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
    public Account(String accno, String name, double initialBalance) {
        this.accno = accno;
        this.name = name;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account created with initial balance: " + initialBalance);
    }
    public void deposit(double amount){
        if (amount>0){
            balance+=amount;
            transactionHistory.add("Deposited: "+ amount +" | Balance: "+balance+" | Time: "+LocalDateTime.now().format(dtf));
            System.out.println("Deposited successfully");
        }else{
            System.out.println("Invalid Deposit Amount");
        }
    }
    public void withdraw(double amount){
        if(amount>0&& amount<=balance){
            balance-=amount;
            transactionHistory.add("Withdrawn: "+amount+"| Balance; "+balance+" | Time: "+LocalDateTime.now().format(dtf));
            System.out.println("Withdrew successfully");
        }else{
            System.out.println("Invalid Withdraw Amount");
        }
    }
    public double getBalance(){
        return balance;
    }
    public void printTransactionHistory(){
        System.out.println("Transaction History for Account: "+ accno);
        for(String transaction: transactionHistory){
            System.out.println(transaction);
        }
    }

}

public class BankSimulation {
    public static void main(String[] args) {
        Account account = new Account("123456","Anand",10000);
        Scanner sc=new Scanner(System.in);
        
        while (true) { 
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    System.out.println("Current Balance: " + account.getBalance());
                    break;
                case 4:
                    account.printTransactionHistory();
                    break;
                case 5:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
            System.out.println();
        }
    }
}
