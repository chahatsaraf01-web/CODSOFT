import java.util.*;

class BankAccount {
    private String customerName;
    private int accNo;
    private double balanceAmt;
    private String address;
    private int age;

    BankAccount(String customerName, int accNo, double balanceAmt,
                String address, int age) {
        this.customerName = customerName;
        this.accNo = accNo;
        this.balanceAmt = balanceAmt;
        this.address = address;
        this.age = age;
    }

    public int getAccNo() {
        return accNo;
    }

    public void withdraw(double amt) {
        if (amt <= balanceAmt) {
            balanceAmt -= amt;
            System.out.println("Amount Withdrawn Successfully");
            System.out.println("Remaining Balance = " + balanceAmt);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void deposit(double amt) {
        balanceAmt += amt;
        System.out.println("Amount Deposited Successfully");
        System.out.println("Current Balance = " + balanceAmt);
    }

    public void checkBalance() {
        System.out.println("Current Balance = " + balanceAmt);
    }

    public void displayCustomer() {
        System.out.println("Name = " + customerName);
        System.out.println("Account Number = " + accNo);
        System.out.println("Balance = " + balanceAmt);
        System.out.println("Address = " + address);
        System.out.println("Age = " + age);
    }
}

class ATM {
    private BankAccount account;

    ATM(BankAccount account) {
        this.account = account;
    }

    public void start() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nATM MENU");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Customer Profile");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Amount to Deposit: ");
                    double depAmt = sc.nextDouble();
                    account.deposit(depAmt);
                    break;

                case 2:
                    System.out.print("Enter Amount to Withdraw: ");
                    double wdAmt = sc.nextDouble();
                    account.withdraw(wdAmt);
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    account.displayCustomer();
                    break;

                case 5:
                    System.out.println("Thank You for Using ATM!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

public class Codsoft_Task3 {
    public static void main(String[] args) {
        BankAccount[] accounts = new BankAccount[2];

        accounts[0] = new BankAccount(
                "Chahat", 101, 50000, "ABC", 18);

        accounts[1] = new BankAccount(
                "Sudhir", 102, 5000000, "XYZ", 40);

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        int search = sc.nextInt();

        BankAccount found = null;

        for (BankAccount acc : accounts) {
            if (acc.getAccNo() == search) {
                found = acc;
                break;
            }
        }

        if (found != null) {
            ATM atm = new ATM(found);
            atm.start();
        } else {
            System.out.println("Account Not Found!");
        }
    }
}