package Encaspulation;

class Bank {

    private double balance;

    public void deposit(double amount) {
        balance = balance + amount;
    }

    public double getBalance() {
        return balance;
    }

    public static void main(String[] args) {

        Bank b1 = new Bank();

        b1.deposit(10000);
        b1.deposit(5000);

        System.out.println("Balance : " + b1.getBalance());
    }
}

