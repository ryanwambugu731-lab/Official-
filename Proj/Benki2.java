package Proj;

import java.util.Scanner;

import Proj.Business.AgentAccounts;
import java.security.SecureRandom;
import java.text.DecimalFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
//import java.util.InputMismatchException;


public class Benki2{
    
    static Scanner enter = new Scanner(System.in);
    static List <Accounts> customerBankAccounts = new ArrayList<>();
    static List <Transactions> allReceipts = new ArrayList<>();
    static List <Transactions> customersReceipts = new ArrayList<>();
    static int firstCustomerAccountNumber = 401893570;
    //static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
    static DateTimeFormatter formater2 = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    static DateTimeFormatter formater = DateTimeFormatter.ofPattern("HH:mm a");
    static long startLock = System.nanoTime();
    static DecimalFormat numFormat = new DecimalFormat("###,###,###.00");

    private static final String CHARS =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private static final SecureRandom random =
            new SecureRandom();

    //classes
    //Customer Accounts class
    public static class Accounts{
        String fullName;
        int idNumber;
        String phoneNumber;
        String address;
        private String kraPin;
        private String accountPassword;
        int accountNum;
        double balance = 0.00F;
        //boolean isLocked = false;
        String dateOfRegister;
    
        public String getPassword(){
        return accountPassword;
    }
        
    }
    
    //Receipts class
    public static class Transactions{
        double sentMoneyAmount;
        double receivedMoneyAmount;
        double transactionCost;
        double newBalance;
        int recipientAccNo;
        String refNo;
        String recipientName;
        String transactionTime;
        String transactionDate;
        String message;
        
    }
    public static String generateWithdrawRef() {

        StringBuilder ref = new StringBuilder("TXN");

        for (int i = 0; i < 6; i++) {
            ref.append(
                CHARS.charAt(
                    random.nextInt(CHARS.length())
                )
            );
        }

        return ref.toString();
    }
    //Methods
    //First menu(Done)
    public static void firstMenu(){

    System.out.println("~~~~~Welcome to the Qwintex Bank App~~~~~");
    System.out.println("Please choose from the options");
    System.out.println("1.Create an account.\n2.Log into account.\n3Leave app.");
    int firstOption = enter.nextInt();
    
    Accounts user = new Accounts();   
        if (firstOption == 1){
            
            createAccount();
            firstMenu();

        }

        else if (firstOption == 2){
            
            Accounts loggedIn = logIn(3);
            if(loggedIn != null){
                secondMenu(loggedIn);
            }

        }
        else if (firstOption == 3){
            System.out.println("Leaving app.....");
            return;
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

        System.out.println("Name:");
        String otherName = enter.next();

        acc.fullName = surName + " " + otherName;


        System.out.println("ID Number:");
        acc.idNumber = enter.nextInt(); 
        
        System.out.println("Phone Number:");
        acc.phoneNumber = enter.next();

        enter.nextLine();
        
        System.out.println("Postal Address:");
        acc.address = enter.nextLine();
        
        System.out.println("KRA PIN:");
        acc.kraPin = enter.nextLine();
        
        accountPassword(acc);
        accountNumberGeneration(acc);
        LocalDateTime date = LocalDateTime.now();

        acc.dateOfRegister = date.format(formater2);
       
        System.out.println("Personal account successfully made for "+acc.fullName+
        ".\nYour account number is "+acc.accountNum);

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
public static Accounts logIn(int trial){

    /*try {

            System.out.print("Enter account number: ");

            int accountNumber = enter.nextInt();

        } catch (InputMismatchException e) {

            System.out.println("Invalid input! Please enter numbers only.");

        } */

    while (trial > 0){

        System.out.println("You have " + trial + " attempts remaining.");
        System.out.println("Enter your Account number:");
        int accNo = enter.nextInt();

        System.out.println("Enter your password:");
        String inPassword = enter.next();

        for (Accounts acc : customerBankAccounts){

            if (acc.accountNum == accNo){

                /*if (acc.isLocked){
                    System.out.println("This account is locked.");
                    return null;
                }
*/
                if (acc.accountPassword.equals(inPassword)){
                    System.out.println("Login successful!");
                    return acc;
                }
            }
        }

        trial--;
        System.out.println("Wrong account number or password.\n");
    }

    // lock account after 3 failed attempts
   
    System.out.println("Too many failed attempts. Login locked for one minute");
    startLock = System.currentTimeMillis()/ 1000;
    padlock();
   
    /*for (Accounts acc : customerBankAccounts){
      System.out.println("Enter your account number to lock:");
        int lockAcc = enter.nextInt();

        if (acc.accountNum == lockAcc){
            acc.isLocked = true;
            System.out.println("Account has been locked.");
        }
    }*/

    return null;
}
public static void padlock(){
    
    if (startLock  == 0){ 
       
    }  

        System.out.println("Press 1 to check how much time is left.");
        int timeCheck = enter.nextInt();

        if (timeCheck == 1){
        
            long checkEnd; 
            checkEnd = System.currentTimeMillis()/ 1000;
            long duration = (checkEnd - startLock) ;
            long durTillUnlock = 60 - duration;
        
            if (duration >= 60){
            System.out.println("Lock is lifted.");
            startLock = 0;
            logIn(3);
            }

            else {
            System.out.println("Account is still locked ");
            System.out.println("Time left is " + durTillUnlock );
            padlock();
            }
    }
    
    
    
}
    //Open second Menu after logging in (Partial)
public static void secondMenu(Accounts loggedIn){
        System.out.println("1.Check account information. \n2.Withdraw from account.");
        System.out.println("3.Deposit money \n4.Transfer money\n5.Logout\n6.Close program");
        int secondChoice = enter.nextInt();

        if(secondChoice == 1){
            accountCheck(loggedIn);
            System.out.println();
            secondMenu(loggedIn);
        }
        else if(secondChoice == 2){
            withdrawalRequest(loggedIn);
            secondMenu(loggedIn);
        }
        else if (secondChoice == 3){

        } 
        else if (secondChoice == 4){

        }
        else if (secondChoice == 5){
            System.out.println("Logging out....");
            loggedIn = null;
            firstMenu();
        }
        else if (secondChoice == 6){
            System.out.println("Leaving app.....");
        }
        else{
            System.out.println("Incorrect input. Try again.");
            secondMenu(loggedIn);
        }
    }
    //withdraw
public static void withdrawalRequest(Accounts loggedIn ){
       
        System.out.println("Enter agent account number:");
        int agAcc = enter.nextInt();

        Business.AgentAccounts foundAgent = null;
        
        for (Business.AgentAccounts agent : Business.businessAgentAccounts){
            
            if (agent.businessAccNum == agAcc){
            foundAgent = agent;
            
            }   
            
            if (foundAgent == null){
        
            System.out.println("Agent not found.");
            return;

            }
        }

    

    System.out.println("Enter withdrawal amount:");
    double withdrawAmount = enter.nextDouble();

    if(withdrawAmount > loggedIn.balance){
        
        System.out.println("Insufficient balance.");
        return;
    }

    System.out.println("Enter account password:");
    String passAcc = enter.next();

    if(loggedIn. getPassword().equals(passAcc)){

        loggedIn.balance -= withdrawAmount;
        foundAgent.businessAccBal += withdrawAmount;
        
        System.out.println("Withdrawal successful!\nNew personal balance:"+loggedIn.balance);
        withdrawReceipt( withdrawAmount,loggedIn,foundAgent);
    }

    else{

        System.out.println("Incorrect password.");
        return;

    }

    }
    //withdrawal receipt
    public static void withdrawReceipt(double withdrawAmount, Accounts loggedIn,AgentAccounts foundAgent){

        Transactions withdrawReceipt = new Transactions();
        withdrawReceipt.sentMoneyAmount = withdrawAmount;
        withdrawReceipt.newBalance = loggedIn.balance;
        withdrawReceipt.recipientAccNo = foundAgent.accountNum;
        withdrawReceipt.recipientName = foundAgent.fullName;
        withdrawReceipt.refNo = generateWithdrawRef();
        LocalTime timeOfTransaction = LocalTime.now();
        withdrawReceipt.transactionTime = timeOfTransaction.format(formater);
        LocalDate dateOfTransaction = LocalDate.now();
        withdrawReceipt.transactionDate = dateOfTransaction.format(formater2);
        
        /*withdrawReceipt.message = String.format(withdrawReceipt.refNo + "Confirmed."+
            " On " +withdrawReceipt.transactionDate+ " at "+ 
            withdrawReceipt.transactionTime +
             "Give Ksh."+ withdrawReceipt.sentMoneyAmount+ 
             " cash to "+withdrawReceipt.recipientName+
            "\nNew M-PESA balance is Ksh"+withdrawReceipt.newBalance+" .");*/

        customersReceipts.add(withdrawReceipt);
        allReceipts.add(withdrawReceipt);

    }
    //Checking account information(Done)
    public static void accountCheck(Accounts loggedIn){
        System.out.println("Full name: " + loggedIn.fullName + "\nID Number: " + loggedIn.idNumber+
                "\nPhone Number: " + loggedIn.phoneNumber + "\nPostal Address: " + loggedIn.address);
        System.out.println("Account Number: " + loggedIn.accountNum + "\nAccount Balance: " + loggedIn.balance);
        
        System.out.println("Account made on "+loggedIn.dateOfRegister);
    }
    //Depositing(Ongoing)
    public static void depositRequest(Accounts loggedIn){
        System.out.println("Your current balance is: " + loggedIn.balance);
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


