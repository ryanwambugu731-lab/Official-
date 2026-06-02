package Ryan;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Bank {

    static Scanner input = new Scanner(System.in);
    static List<Accounts> accountsList = new ArrayList<>();
    static int nextAccountNumber = 101427;
    static List<Transactions> receipts = new ArrayList<>();
    //Classes
static class Accounts{
    String full_name;
    int id_number;
    int phone_no;
    String kra_pin;
    String address;
    String password;
    int account_num;
    double balance = 0.00;
}

static class Transactions{
    double sentAmount;
    double new_balance;
    double transaction_cost;

}
//Methods

//generation of passwords
public static void password_create(Accounts acc){
   
    System.out.println("Enter new password");
    String new_password = input.next();
    System.out.println("Confirm your password");
    String password_check = input.next();
   
    if (!new_password.equals(password_check)) {
        System.out.println("please try again");
        password_create(acc);
    }
    else {
        acc.password = new_password;
    }
}
//Account Number generation
public static void generateAccountNumber(Accounts acc){
    acc.account_num = nextAccountNumber ++;
}

//creation of an account 
public static void createAccount(){
    
    Accounts acc = new Accounts();

    System.out.println("To create a new account please put in the following information.");
    System.out.println("Pleasse key in your full name:");
    input.nextLine();
    acc.full_name = input.nextLine(); 

    System.out.println("Please key in your ID number:");
    acc.id_number = input.nextInt();

    System.out.println("Please key in you phone number:");
    acc.phone_no = input.nextInt();

    System.out.println("Please key in you KRA PIN:");
    acc.kra_pin = input.next();

    System.out.println("Please key in your postal addres:");
    input.nextLine();
    acc.address = input.nextLine();

    password_create(acc);
    generateAccountNumber(acc);

    accountsList.add(acc);
    
    System.out.println("Account created successefully:\nYour account number is:" + acc.account_num);
    
} 

//Login 
public static Accounts login() {
    input.nextLine();
    System.out.println("Enter account number or full name:");
    String identifier = input.nextLine();

    System.out.println("Enter pasword:");
    String password = input.nextLine();

    for (Accounts acc : accountsList){
       //Case 1
        if (identifier.matches("\\d+")){
            int accNo = Integer.parseInt(identifier);

            if (acc.account_num == accNo && acc.password.equals(password)){
            
                return acc;
                }
            }   
        //Case 2
        else{
                if (acc.full_name.equalsIgnoreCase(identifier) 
                    && acc.password.equals(password)){
                    return acc;
                }
            }
    }
    return null;

}

//depositing of money
public static void deposit(Accounts acc){

    System.out.println("Your current account balance is: " + acc.balance);
    System.out.println("How much do you want to deposit: ");
        double depositAmount = input.nextDouble();
        while (depositAmount<= 0) {
            System.out.println("Invalid amount");
            depositAmount = input.nextDouble();
        }
        acc.balance += depositAmount;
    System.out.println("Deposit successful. New account balance is: "+ acc.balance);
}

//withdrawal of money
public static void withdraw(Accounts acc){
    System.out.println("Your current account balance is: " + acc.balance);
    System.out.println("How much do you want to withdraw: ");
    double withdrawalAmount = input.nextDouble();

    while (withdrawalAmount<= 0) {
            System.out.println("Invalid amount");
            withdrawalAmount = input.nextDouble();
        }    
    acc.balance -= withdrawalAmount;
}

//access to the full information
public static void viewAccount(Accounts acc){
    
    System.out.println("Full name:" + acc.full_name);
    System.out.println("ID number:" + acc.id_number);
    System.out.println("Phone Number:" + acc.phone_no);
    System.out.println("KRA PIN:" + acc.kra_pin);
    System.out.println("Postal Address:" + acc.address);
    System.out.println("Account Balance:" + acc.balance);
}

//opens second menu
public static void optionMenu(Accounts acc){
    System.out.println("Choose an option");
                System.out.println
                ("1.View Account\n2.Transact\n3.Logout\n4.Close program");
                
                int choose = input.nextInt();
                
                while (choose != 4){
                    switch(choose){
                        case 1: 
                            viewAccount(acc);
                            break;

                        case 2: 
                        transaction(acc);
                        case 3:
                            return;
                        
                        case 4:
                            System.out.println("Program Shutting Down.......");
                            break;
                    
                        default:
                            System.out.println("Invalid input. Try again.");
                            optionMenu(acc);
                            }
                }
}

//Making of transactions
public static void transaction(Accounts acc){

    Transactions receipt = new Transactions();

    System.out.println("Choose an option: \n1.Deposit\n2.Withdraw");
    System.out.println("3.Send Money\n4.Check past Transactions");
        int trans_option = input.nextInt();


        switch (trans_option){
            case 1:
                deposit(acc);
                break;
            case 2:
                withdraw(acc);
                break;
            case 3:
                sendMoney(acc,receipt);
                break;
            case 4:
                break;
            default:
        }
}

public static void receiptMaker(Accounts acc,Transactions receipt){
    //if(){}
    System.out.println("Confirmed sh." + receipt.sentAmount + " sent to" + 
    acc.full_name + " on.New account balance is sh."+acc.balance+
    ". Transaction cost is sh."+receipt.transaction_cost);
}

public static void sendMoney(Accounts acc,Transactions receipt){
    
    System.out.println("Account Balance: "+ acc.balance);
    System.out.println("Enter account number of the recipient:");
        double recipient_account = input.nextDouble();
    
    System.out.println("Enter amount:");
        receipt.sentAmount = input.nextDouble();
    
        if(receipt.sentAmount <=1000){
            receipt.transaction_cost = 27;
        }
        else if(receipt.sentAmount <=5000){
            receipt.transaction_cost = 69;}

        else if(receipt.sentAmount <= 10000){
            receipt.transaction_cost = 101;
        }

        else if(receipt.sentAmount <= 250000){
            receipt.transaction_cost = 376;
        }
        else if(receipt.sentAmount <= 50000){
            receipt.transaction_cost = 1500;
        }
        else {
            receipt.transaction_cost = (5/100) * receipt.sentAmount;
        }
    acc.balance = acc.balance - receipt.transaction_cost - receipt.sentAmount;
    long time = System.currentTimeMillis();

    
    }
        

//Menu work 
public static void programStart(){
    System.out.println("\n!!~~~~~~ Welcome to the application ~~~~!!");
    System.out.println("Please choose an option:");
    System.out.println("1. Create an account");
    System.out.println("2. Login to your account");
    int choice = input.nextInt();
    
    switch (choice) {
        case 1:
            
        createAccount();    
        programStart();
            break;
        
        case 2:
            Accounts user = login();
            
            if (user != null){
        
            System.out.println("Login successfull\n");
            optionMenu(user);   
            }

            if(user == null){
            System.out.println("Invalid credentials. Try again");
            user = login();        
            }
            
            optionMenu(user);
                
            break;
        
        default:
            System.out.println("Invalid choice! Try again");
            programStart();

    }
}

//Program Start
public static void main(String[]args){
    
    programStart();
    }
}