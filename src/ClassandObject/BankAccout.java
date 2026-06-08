package ClassandObject;

class BankAccount {

    int accountNumber;
    String accountHolderName;
    double balance;

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Balance: " + balance);
        System.out.println();
    }

    public static void main(String[] args) {

        BankAccount b1 = new BankAccount();
        BankAccount b2 = new BankAccount();
        BankAccount b3 = new BankAccount();

        b1.accountNumber = 1001;
        b1.accountHolderName = "Prasanna";
        b1.balance = 10000;

        b2.accountNumber = 1002;
        b2.accountHolderName = "Arun";
        b2.balance = 25000;

        b3.accountNumber = 1003;
        b3.accountHolderName = "Ram";
        b3.balance = 15000;

        b1.display();
        b2.display();
        b3.display();
    }
}
