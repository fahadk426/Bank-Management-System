
import java.util.Scanner;

class BankApplication{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Bank Name:");
        String bankName = sc.nextLine();
        System.out.println("Enter User Id");
        int userId = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter User Name:");
        String userName = sc.nextLine();
        System.out.println("Enter Account Number:");
        long accountNumber = sc.nextLong();
        sc.nextLine();
        System.out.println("Enter Account Type:");
        String accountType = sc.nextLine();
        System.out.println("Enter Balance:");
        double balance = sc.nextDouble();

        Bank b = new Bank(bankName,userId,userName,accountNumber,accountType,balance);
        
        int choice = sc.nextInt();

        do{
            System.out.println("1. Display Complete Details");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Check Balance");
            System.out.println("5. Display Account Summary");
            System.out.println("6. Check Minimum Balance");
            System.out.println("0. Exit");
            
        

        switch (choice){
            case 1:
                b.displayBankDetails();
                b.displayUserDetails();
                b.displayAccountDetails();
                break;

            case 2:
                System.out.println("Enter the Deposit Amount");
                double deposit = sc.nextDouble();
                boolean res = b.deposit(deposit);
                if(res == true){
                    System.out.println("Deposit succeeded");
                } else{
                    System.out.println("Deposit failed");
                }
                b.checkBalance();
                break;

            case 3:
                System.out.println("Enter the Amount to withdraw");
                double withdraw = sc.nextDouble();
                boolean withdrawResult = b.deposit(withdraw);
                if(withdrawResult == true){
                    System.out.println("Withdraw succeeded");
                } else{
                    System.out.println("Withdraw failed");
                }
                b.checkBalance();
                break;

            case 4:
                double temBalance = b.checkBalance();
                System.out.println("Balance = " +temBalance);
                break;
            
            case 5:
                String summary = b.createAccountSummary();
                System.out.println("Account Summary:" +summary);
                break;

            case 6:
                System.out.println("Enter the minimum balance");
                double initialBal = sc.nextDouble();
                boolean bal = b.hasMinimunBalance(initialBal);
                if (bal==true){
                    System.out.println("Minimum balance is maintained");
                } else {
                    System.out.println("Minimum balance is not maintained");
                }

            case 0:
                System.out.println("Closing Byee!!");
                        }
            }while(choice==0);
        sc.close();

    }
}