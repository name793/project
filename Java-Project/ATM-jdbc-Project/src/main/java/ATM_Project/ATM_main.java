package ATM_Project;

import java.util.Scanner;

public class ATM_main {
    public static void main(String[] args) {
        IATM atm = (IATM) new ATM();  // ✅ upcasting works now
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("====ATM SYSTEM====");
            System.out.println("1. Create Account\n2. Deposit Money\n3. Withdraw Money\n4. Check Balance\n5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1: atm.createAccount(scanner); break;
                case 2: atm.deposit(scanner); break;
                case 3: atm.withdraw(scanner); break;
                case 4: atm.checkBalance(scanner); break;
                case 5:
                    System.out.println("Thank You!");
                    System.exit(0);
                default:
                    try {
                        throw new InvalidChoiceException("ENTER PROPER INTEGER INPUT");
                    } catch (InvalidChoiceException e) {
                        System.out.println(e.getMessage());
                    }
            }
        }
    }
}
