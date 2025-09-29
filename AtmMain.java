import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
class Atm{
    int pin = 906520;
    private float balance = 0;
    private List<String> transactionHistory = new ArrayList<>();

    public void checkPin(){
        Scanner sc = new Scanner(System.in);
        int attempts = 3;
        while(attempts > 0){
            System.out.println("Enter Your 6 digit Atm Pin No:");
            int PIN = sc.nextInt();
            if(pin == PIN){
                accountType();               
                return;
            }else{
                attempts--;
                if(attempts > 0){
                    System.out.println("Attempt Left: " + attempts);
                    System.out.println("Please enter the correct Pin.");
                }else {
                    System.out.println("No attempts left. Exiting...");
                    System.exit(0);
                }
             
            }
        }
        
    }
    public void accountType(){
        System.out.println("Select Your Account Type");
        System.out.println("1. Saving Account");
        System.out.println("2. Current Account");

        Scanner sc = new Scanner(System.in);
        int accountType = sc.nextInt();
        switch(accountType){
            case 1:
                System.out.println("You have selected Saving Account");
                Menu();
                break;
            case 2:
                System.out.println("You have selected Current Account");
                Menu();
                break;
            default:
                System.out.println("Please Enter a Valid Option");
                accountType();
        }
    }
    public void Menu(){
        System.out.println("1. Account Balance Inquairy");
        System.out.println("2. Cash Withdrawal");
        System.out.println("3. Cash Deposit");
        System.out.println("4. Pin Change");
        System.out.println("5. Transation History");
        System.out.println("6. Bank Transfer");
        System.out.println("7. Mobile Banking");
        System.out.println("8. Exit");
        
        System.out.println("Enter the Option You want to Performed");
        Scanner sc = new Scanner(System.in);
        int option = sc.nextInt();

        switch(option){
            case 1:
                BalanceInquairy();
                break;
            
            case 2:
                CashWithdrawal();
                break;

            case 3:
                CashDeposite();
                break;

            case 4:
                PinChange();
                break;

            case 5:
                TransationHistory();
                break;
            case 6:
                BankTransfer();
                break;
            case 7:
                MobileBanking();
                break;
            case 8:
                System.out.println("Thank You for Using ATM");
                System.exit(0);
                break;
            
            default:
                System.out.println("Please Enter a Valid OPtion ");
                Menu();
        }

    }

    public void BalanceInquairy(){
        System.out.println("Avilable Balance:"+ "  "+ balance);
        Menu();
    }

    public void CashDeposite(){
        System.out.println("Enter the Amount to be Deposit");
        Scanner sc = new Scanner(System.in);
        float Amount = sc.nextFloat();
        balance += Amount;
        String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        transactionHistory.add("Deposited: " + Amount + " | Balance: " + balance + " | Time: " + time);
        System.out.println("Amount is Deposite Successfully");
        System.out.println("Avilable Balance is"+ " "+ balance);
        Menu();
    }

    public void CashWithdrawal(){
        System.out.println("Enter the Amount to be Withdraw");
        Scanner sc = new Scanner(System.in);
        float Amount = sc.nextFloat();
        if(Amount>balance){
            System.out.println("Insufficient Balance!..");
        }else{
            balance -= Amount;
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            transactionHistory.add("Withdrawn: " + Amount + " | Balance: " + balance + " | Time: " + time);
            System.out.println("Amount is Withdrawl Successfully");
            System.out.println("Avilable Balance is"+ " "+ balance);
        }
        Menu();
    }

    public void PinChange(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Previous Pin");
        
        int CurrentPin = sc.nextInt();
        
        if(CurrentPin == pin){
            System.out.println("Enter Your new  Pin");
            int newPin = sc.nextInt();

            System.out.println("Confirm Your Your new  Pin");
            int confirmPin = sc.nextInt();

            if(newPin == confirmPin){
            updatePin(newPin);
            System.out.println("Your Pin is change Successfully");

            }  else{
            System.out.println("Please Enter the Confirm Pin same as New Pin");
            updatePin(newPin);
            }
        }else{
            System.out.println("Sorry Incorrect Pin , Please Try Again");
            System.out.println("Enter the correct Current Atm Pin");
            PinChange();
        }
        checkPin();

    }
    private void updatePin(int newPin){
        this.pin = newPin;
    }

    public void TransationHistory(){
        if(transactionHistory.isEmpty()){
            System.out.println("No transactions yet.");
        } else {
            System.out.println("Transaction History:");
            for(String record : transactionHistory){
                System.out.println(record);
            }
        }
        Menu();
    }

    public void BankTransfer(){
        System.out.println("Enter the valid Bank Account Number:");
        Scanner sc = new Scanner(System.in);
        long  AccNumber = sc.nextLong();
        sc.nextLine(); 
        System.out.println("Enter the Bank IFSC Code:");
        String IFSC = sc.nextLine();
        System.out.println("Enter the Amount to be Transfer:");       
        float Amount = sc.nextFloat();
        if(Amount>balance){
            System.out.println("Insufficient Balance!..");
        }else{
            balance -= Amount;
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            transactionHistory.add("Bank Transfer: " + Amount + " | Balance: " + balance + " | Time: " + time);
            System.out.println("Amount is Transfer Successfully in "+ " "+ AccNumber);
            System.out.println("Avilable Balance is"+ " "+ balance);
        }
        Menu();
    }

    public void MobileBanking(){
        System.out.println("Enter the Resistered Mobile Number:");
        Scanner sc = new Scanner(System.in);
        long MobileNumber = sc.nextLong();
        int OTP = generateOtp();
        System.out.println("DEBUG: OTP is " + OTP);
        System.out.println("Enter the Otp Sent in resistered Moile Number:");
        int EnteredOtp = sc.nextInt();
        if (EnteredOtp == OTP) {
            System.out.println("OTP Verified Successfully!");
            MobileBank_Sys();
        } else {
            System.out.println("Invalid OTP. Try again.");
            MobileBanking();
        }
        Menu();
    }
    private int generateOtp() {
        Random rand = new Random();
        return 100000 + rand.nextInt(900000); // Generates a 6-digit OTP
    }
    public void MobileBank_Sys(){
        System.out.println("Select the Mobile Banking Option");
        System.out.println("1. Withdrawal");
        System.out.println("2. Deposit");
        System.out.println("3. Bank Transfer");
        System.out.println("4. Check Balance");
        System.out.println("5. Exit");
        System.out.println("Enter the Option You want to Performed");

        Scanner sc = new Scanner(System.in);
        int option = sc.nextInt();
        switch(option){
            case 1:
                CashWithdrawal();
                break;
            case 2:
                CashDeposite();
                break;
            case 3:
                BankTransfer();
                break;
            case 4:
                BalanceInquairy();
                break;
            case 5:
                System.exit(0);
                break;
            default:
                System.out.println("Please Enter a Valid Option");
                MobileBank_Sys();
        }
    }
}
public class AtmMain{
    public static void main(String[] args) {
        Atm obj = new Atm();
        obj.checkPin();
    }
}