package Proj;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
// import java.util.InputMismatchException;

//Class
public class Business extends Benki2{

    static Scanner input = new Scanner(System.in);
    static int firstAgentNo = 1397196;
    static List <AgentAccounts> businessAgentAccounts = new ArrayList<>();
    

    public static class AgentAccounts extends Benki2.Accounts{
        
        double businessAccBal = 0.00;
        int businessAccNum ;
        String agentPassword;
        Accounts linkedAccount;
        
    }

//First Menu (Ongoing)
public static void busFirstMenu(){
    System.out.println("Please choose an option.");
    System.out.println("1.Create a business account.");
    System.out.println("2.Login to business account.");
    System.out.println("3.Close program.");
    
    int firstMenuOption = input.nextInt();
    AgentAccounts loggingIn = loginBusiness(3);
    
    if(firstMenuOption == 1){
        
        createBusiness();

        }
    else if (firstMenuOption == 2) {
        
        loginBusiness(3);

        }
    else if (firstMenuOption==3) {
        
        return;

    }
    else{
        
        System.out.println("Invalid option. Please try again.");
        busFirstMenu();
        
        }
}
public static void createAgentAcc(){
     
    AgentAccounts agent = new AgentAccounts();
    agentNoGen(agent);
    passwordGen(agent);
    System.out.println("Agent account succesfully created for "+agent.fullName);
    System.out.println("Your agent account number is: " + agent.businessAccNum);
    

    businessAgentAccounts.add(agent);
    
    agent.linkedAccount = Benki2.logIn(3);

}
public static AgentAccounts loginBusiness(int trial){
    
    /*try {

            System.out.print("Please enter your agent account number:");

            int accountNumber = input.nextInt();

            System.out.println("Account number is: " + accountNumber);

        } catch (InputMismatchException e) {

            System.out.println("Invalid input! Please enter numbers only.");

        } 
            */

    while(trial > 0){
    
    System.out.println("Please enter your agent account number:");
    int accTrialNo = input.nextInt();

    System.out.println("Enter account password ");
    String trialPassword = input.next();

        
    for (AgentAccounts account : businessAgentAccounts){
        if (accTrialNo == account.businessAccNum && 
            trialPassword.equals(account.agentPassword)){
         
            return account;
        }
    }  
    trial--;
}

        System.out.println("Too many failed attempts. Login locked for one minute");
        startLock = System.currentTimeMillis()/ 1000;
        padlockBus();
        
        return null;
}
public static void padlockBus(){
    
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
            loginBusiness(3);
            }

            else {
            System.out.println("Account is still locked ");
            System.out.println("Time left is " + durTillUnlock );
            padlockBus();
            }
    }
    
    
    
}

public static void agentNoGen(AgentAccounts agent){
    agent.businessAccNum = firstAgentNo;
    firstAgentNo ++;

}
public static void createBusiness(){

    System.out.println("Do you have a Qwintex basic account?\n1.Yes\n2.No");
    int questionOne = input.nextInt();

    if(questionOne == 1){
        Accounts acc = Benki2.logIn(3);

        if (acc != null){

            createAgentAcc();

        }
    }
    else if (questionOne == 2){

        Benki2.createAccount();
        Accounts acc = Benki2.logIn(3);

        if(acc != null){
            createAgentAcc();
        }
        
    }
    else{
        System.out.println("Invalid response. Try again.");
        createBusiness();
        
    }
}
public static void passwordGen(AgentAccounts agent){
    String newPasword;
        String confirmPassword;
        System.out.println("Enter a new account password:");
            newPasword = enter.next();
            
        System.out.println("Confirm pasword:");
            confirmPassword=enter.next();
        
            if (!newPasword.equals(confirmPassword)){
                System.out.println("Passwords do not match. Please try again.");
                passwordGen(agent);
            }
            else{
                agent.agentPassword = newPasword;
            }
}
//transfer method
public static void transfer(AgentAccounts agent){
    
    System.out.println("Enter amount to be sent:");
    double sendAmount = enter.nextDouble(); 

    if (sendAmount > agent.businessAccBal){
        System.out.println("Insufficient business balance.");
        return;
    } 

    System.out.println("Please enter agent account password:");
    String transferPass = enter.next();

    if (!agent.agentPassword.equals(transferPass) ){

        System.out.println("Incorrect password. ");
        return;

    }
    else {

        agent.businessAccBal -= sendAmount;
        agent.balance += sendAmount;

        System.out.println("Transfer successfull.");
        System.out.println("Business account balance: "+agent.businessAccBal);
        System.out.println("Personal account balance: "+agent.balance);

    }

}
//withdrawal method
public static void withdrawal(){
    
}
public static void BusSecondMenu(AgentAccounts loggedIn){
    System.out.println("1. Transfer Money to Personal Account");
    System.out.println("2. Customer Withdrawal");
    System.out.println("3. Customer Deposit ");
    int process = enter.nextInt();

    if(process == 1){
    
    transfer(loggedIn);

    }
    else if (process == 2){

    }
    else if (process == 3){

    }

}
public static void main(String[] args) {
    
    System.out.println("Welcome to the Qwintex Business App");
    busFirstMenu();

    /*try {

            System.out.print("Enter account number: ");

            int accountNumber = input.nextInt();

            System.out.println("Account number is: " + accountNumber);

        } catch (InputMismatchException e) {

            System.out.println("Invalid input! Please enter numbers only.");

        }*/
}
}
