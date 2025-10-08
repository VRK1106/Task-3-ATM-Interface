import java.util.Scanner;

public class atm {
    account obj = new account();
    atm(){
        System.out.println("Welcome to ATM Interface");
        System.out.println("------------------------");
    }

    int ch;
    void selectprocess(Scanner sc){
        System.out.print("1.Deposit\n2.Withdraw\n3.Check Balance\n4.Exit\nSelect what to do: ");
        ch = sc.nextInt();
        switch(ch){
            case 1 -> deposit(sc);
            case 2 -> withdraw(sc);
            case 3 -> checkbalance(sc);
            case 4 -> {System.out.println("\nThankyou for using our service."); System.exit(0);}
            default -> System.out.println("Invalid input");
        }
    }

    void deposit(Scanner sc){
        System.out.println("Deposit Window:");
        System.out.println("-----------------");
        System.out.print("\nEnter the amount to be deposited: ");
        if(sc.hasNextDouble()){
            double dep_amt = sc.nextDouble();
            obj.balance += dep_amt;
            System.out.println("\nAmount deposited successfully!");
            System.out.println("\nCurrent balance: " + obj.balance + "\n");
        }
        else{
            System.out.println("\nInvalid input! Please enter a valid amount.");
            deposit(sc);
        }
        selectprocess(sc);
    }

    void withdraw(Scanner sc){
        System.out.println("Withdraw Window:");
        System.out.println("-----------------");
        System.out.print("\nEnter the amount to be withdrawn: ");
        if(!sc.hasNextDouble()){
            System.out.println("\nInvalid input! Please enter a valid amount.");
            sc.next();
            withdraw(sc);
        }
        else{double with_amt = sc.nextDouble();
        if(with_amt>obj.balance){
            System.out.println("\nPayemnt failed! Insufficient balance.");
        }
        else{
            obj.balance -= with_amt;;
            System.out.println("\nTransaction Successful!\nCurrent balance: " + obj.balance + "\n");
            }
        }
        selectprocess(sc);
    }

    void checkbalance(Scanner sc){
        System.out.println("\nYour Current Balance is: " + obj.balance + "\n");
        selectprocess(sc);
    }
}
