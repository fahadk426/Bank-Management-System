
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
        b.displayBankDetails();
        b.displayUserDetails();
        b.displayAccountDetails();
        b.createAccountSummary();
        b.hasMinimunBalance(balance);

        sc.close();

    }
}