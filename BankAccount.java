class BankAccount {
    String accountHolder;
    int accountNumber;
    double balance;
    void display(){
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
    public static void main(String[] args){
        BankAccount b1 = new BankAccount();
        b1.accountHolder = "Arun";
        b1.accountNumber = 12345;
        b1.balance = 50000;
        BankAccount b2 = new BankAccount();
        b2.accountHolder = "Thilaga";
        b2.accountNumber = 67890;
        b2.balance = 70000;
        b1.display();
        b2.display();
    }
}
