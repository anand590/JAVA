import java.util.Scanner;

public class fundtransfer {
    public static void main(String[] args) {
        fundtransfer and = new fundtransfer();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the type of transaction you want to perform");
        System.out.println("1.NEFT");
        System.out.println("2.UPI");
        System.out.println("3.IMPS");
        System.out.println("4.Mobile Wallet");
        int choice = sc.nextInt();

        switch (choice) {
            case 1: {
                System.out.println("Enter the account number and amount to be transferred");
                long accNo = sc.nextLong();
                double amount = sc.nextDouble();
                and.transfer(accNo, amount);
                break;
            }
            case 2: {
                System.out.println("Enter the UPI ID and amount to be transferred");
                String upiId = sc.next();
                double amount = sc.nextDouble();
                and.transfer(upiId, amount);
                break;
            }
            case 3: {
                System.out.println("Enter the account number, amount, and whether it is immediate");
                long accNo = sc.nextLong();
                double amount = sc.nextDouble();
                boolean isImmediate = sc.nextBoolean();
                and.transfer(accNo, amount, isImmediate);
                break;
            }
            case 4: {
                System.out.println("Enter the mobile number and amount to be transferred");
                String mobileNo = sc.next();
                double amount = sc.nextDouble();
                and.transfer(mobileNo, amount);
                break;
            }
            default:
                System.out.println("Invalid transaction type");
        }
        sc.close();
    }

    public void transfer(long accNo, double amount) {
        System.out.println("Transaction is successful via NEFT");
    }

    public void transfer(String UPI_ID,Double amount){
        if (amount > 100000) {
            System.out.println("Transaction is failed via UPI");
        } else {
            System.out.println("Transaction is successful via UPI");
        }
    }

    public void transfer(long accNo, double amount, boolean isImmediate) {
        if (isImmediate==true) {
            System.out.println("Transaction is successful via IMPS");
        } else {
           transfer(accNo, amount);
        }
    }

    public void transfer(String mobileNo, double amount) {
        System.out.println("Transaction is successful via Mobile Wallet");
    }
}
