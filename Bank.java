import java.util.*;

class Account {
    private double balance;
    private String accountname;
    private List<String> transactionhsitory;

    public Account(String accountname,double balance) {
        this.accountname=accountname;
        this.balance=balance;
        this.transactionhsitory=new ArrayList<>();
        transactionhsitory.add("account opend with initial balance  "+balance);
        System.out.println("account opend for "+accountname+"with initial balance  "+balance);
    }

    public void deposit(double amount) {
        if(amount<=0) {
            System.out.println("Deposit must be postive");
            return;
        }
        balance+=amount;
        transactionhsitory.add("deposited:"+amount +"   "+"new balance:"+balance);
        System.out.println("amount deposited "+amount);
    }

    public void withdrawal(double amount) {
        if(amount<0) {
            System.out.println("withdrawl must be postive");
            return;
        }
        if(amount>balance) {
            System.out.println("insufficient balance");
            transactionhsitory.add("failed withdrawl amount "+amount+"  "+"balance"+balance);
            return;
        }
        balance-=amount;
        transactionhsitory.add("withdrawl:"+amount +"   "+"new balance:"+balance);
        System.out.println("amount withdrawl "+amount);        
    }

    public double getbalance(){
        return balance;
    }

    public void transactionhsitory() {
        System.out.println("===Transaction History===");
        for (String trans :transactionhsitory) {
            System.out.println(trans);           
        }
    }
}


class Bank {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Map<String,Account> accounts =new HashMap<>();

        int choice;
        do {
            System.out.println("\n==== Bank Main Menu ====");
            System.out.println("1. Create Account");
            System.out.println("2. Login to Existing Account");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    System.out.print("Enter account holder name: ");
                    String newName = sc.nextLine();
                    if (accounts.containsKey(newName)) {
                        System.out.println("Account already exists with that name.");
                        break;
                    }
                    System.out.print("Enter initial balance: ");
                    double initialBalance = sc.nextDouble();
                    Account newAccount = new Account(newName, initialBalance);
                    accounts.put(newName, newAccount);
                    break;

                case 2:
                    System.out.print("Enter account holder name: ");
                    String existingName = sc.nextLine();
                    if (!accounts.containsKey(existingName)) {
                        System.out.println("Account not found.");
                        break;
                    }

                    Account currentAccount = accounts.get(existingName);
                    int accChoice;
                    do {
                        System.out.println("\n--- Account Menu for " + existingName + " ---");
                        System.out.println("1. Deposit");
                        System.out.println("2. Withdraw");
                        System.out.println("3. View Balance");
                        System.out.println("4. View Transaction History");
                        System.out.println("5. Logout");
                        System.out.print("Enter your choice: ");
                        accChoice = sc.nextInt();

                        switch (accChoice) {
                            case 1:
                                System.out.print("Enter amount to deposit: ");
                                double depositAmt = sc.nextDouble();
                                currentAccount.deposit(depositAmt);
                                break;
                            case 2:
                                System.out.print("Enter amount to withdraw: ");
                                double withdrawAmt = sc.nextDouble();
                                currentAccount.withdrawal(withdrawAmt);
                                break;
                            case 3:
                                System.out.println("Current balance: $" + currentAccount.getbalance());
                                break;
                            case 4:
                                currentAccount.transactionhsitory();
                                break;
                            case 5:
                                System.out.println("Logging out...");
                                break;
                            default:
                                System.out.println("Invalid option. Try again.");
                        }

                    } while (accChoice != 5);
                    break;

                case 3:
                    System.out.println("Exiting the bank. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 3.");
            }

        } while (choice != 3);
    }
}