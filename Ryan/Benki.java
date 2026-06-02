package Ryan;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Benki{
    
    static Scanner enter = new Scanner(System.in);
    static List <Accounts> customerBankAccounts = new ArrayList<>();
    static List <Transactions> allReceipts = new ArrayList<>();
    static List <Transactions> customersReceipts = new ArrayList<>();
    static int firstCustomerAccountNumber = 401893570;
    
    //classes
    //Customer Accounts class
    public static class Accounts{
        String fullName;
        int idNumber;
        String phoneNumber;
        String address;
        String kraPin;
        String accountPassword;
        int accountNum;
        double balance = 0.00F;
    }
    //Agent Accounts class
    public static class AgentAccounts extends Accounts{
        double businessAccountBalance = 0.00;
        double businessAccountNumber;
    }
    //Receipts class
    public static class Transactions{
        double sentMoneyAmount;
        double receivedMoneyAmount;
        double transactionCost;
        double newBalance;
        int recipientAccNo;
    }

    //Methods
    //First menu(Done)
    public static void firstMenu(){

    System.out.println("~~~~~Welcome to the Qwintex Bank App~~~~~");
    System.out.println("Please choose from the options");
    System.out.println("1.Create an account.\n2.Log into account.");
        int firstOption = enter.nextInt();
        
        if (firstOption == 1){
            createAccount();
            firstMenu();
        }

        else if (firstOption == 2){
            Accounts user = logIn();
            if (user != null){
                secondMenu(user);
            }

        }
        else {
            System.out.println("Invalid option. Try again.");
            firstMenu();
        }

    }
    //create account(Done)
    public static void createAccount(){

        Accounts acc = new Accounts();
        
        
        System.out.println("Surname:");
        String surName = enter.next();

        System.out.println("Other Name:");
        String otherName = enter.next();

        acc.fullName = surName + " " + otherName;


        System.out.println("ID Number:");
        acc.idNumber = enter.nextInt(); 
        
        System.out.println("Phone Number:");
        acc.phoneNumber = enter.next();

        enter.nextLine();
        
        System.out.println("Potal Address:");
        acc.address = enter.nextLine();
        
        System.out.println("KRA PIN:");
        acc.kraPin=enter.nextLine();
        
        accountPassword(acc);
        accountNumberGeneration(acc);
        
        System.out.println("New account made for "+acc.fullName+
        "\nYour account number is "+acc.accountNum);

        customerBankAccounts.add(acc);
    }
    //password making(Done)
    public static void accountPassword(Accounts acc){
        String newPasword;
        String confirmPassword;
        System.out.println("Enter your new account password:");
            newPasword = enter.next();
            
        System.out.println("Confirm pasword:");
            confirmPassword=enter.next();
        
            if (!newPasword.equals(confirmPassword)){
                accountPassword(acc);
            }
            else{
                acc.accountPassword=newPasword;
            }
        }
    //account numbeer generation(Done)
    public static void accountNumberGeneration(Accounts acc){
        acc.accountNum = firstCustomerAccountNumber;
        firstCustomerAccountNumber ++;
    }
    //log in to account(Done)
    public static Accounts logIn(){
        System.out.println("Please enter your Account number.");
        String identifier = enter.next();

        System.out.println("Enter your password");
        String inPassword = enter.next();

        int accNo = Integer.parseInt(identifier);

        for(Accounts acc : customerBankAccounts){
            if(accNo == acc.accountNum && acc.accountPassword.equals(inPassword) ){
                return acc; 
                }
            }
        return null;   
        }
    //Open second Menu after logging in (Partial)
    public static void secondMenu(Accounts acc){
        System.out.println("1.Check account information. \n2.Withdraw from account.");
        System.out.println("3.Transfer money\n4.Logout\n5.Close program");
        int secondChoice = enter.nextInt();

        if(secondChoice == 1){
            accountCheck(acc);
            secondMenu(acc);
        }
        else if(secondChoice == 2){

        }
        else if (secondChoice == 3){

        } 
        else if (secondChoice == 4){

        }
    }
    //Checking account information(Done)
    public static void accountCheck(Accounts acc){
        System.out.println("Full name: " + acc.fullName + "\nID Number: " + acc.idNumber+
                "\nPhone Number: " + acc.phoneNumber + "\nPostal Address: " + acc.address);
        System.out.println("KRA PIN: "+acc.kraPin + "\nAccount Number: " + acc.accountNum + "\nAccount Balance: " + acc.balance);
        System.out.println();
    }
    //Depositing(Ongoing)
    public static void deposit(Accounts acc){
        System.out.println("Your current balance is: ");
    }
    //Withdrawing money from account(Ongoing)
    public static void withdrawal(){
        System.out.println("How are you withdrawing your money:\n1.From Qwintex Agent\n2.From ATM");
        int withdrawalOption = enter.nextInt();
        if(withdrawalOption == 1){
            System.out.println("Enter Agent account number");

        }
    }
    
    
    //Program Start(Ongoing)
    public static void main (String[]args){
        
        firstMenu();
          }
}

