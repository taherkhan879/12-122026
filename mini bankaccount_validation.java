// Note: Do not change the class name or instance variable names.
// Store values in the object's instance variables.
// Validate the values before printing the output.

import java.util.Scanner;

class BankAccount {
    String accountHolder;
    int balance;
    int depositAmount;

    public static void main(String[] args) {
        // Write your code here
        Scanner sc=new Scanner(System.in);
        BankAccount b=new BankAccount();
        b.accountHolder=sc.nextLine();
        b.balance=sc.nextInt();
        b.depositAmount=sc.nextInt();
        if (b.accountHolder.length()>=3 ){
            if(b.balance>0){
                if(b.depositAmount>0){
           
        System.out.println("Account Holder: "+b.accountHolder);
            System.out.println("Initial Balance: "+b.balance);
                System.out.println("Deposit Amount: "+b.depositAmount);
                    System.out.println("Final Balance: "+(b.balance+b.depositAmount));
                }else{
                    System.out.println("Error: Balance and deposit amount must be greater than zero.");
                }
            }else{
                System.out.println("Error: Balance and deposit amount must be greater than zero.");
            }
        }else{
            System.out.println("Error: Account holder name cannot be empty.");
        }
        
    }
}
