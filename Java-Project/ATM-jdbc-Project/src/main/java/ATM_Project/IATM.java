package ATM_Project;

import java.util.Scanner;

public interface IATM {
    void createAccount(Scanner scanner);
    void deposit(Scanner scanner);
    void withdraw(Scanner scanner);
    void checkBalance(Scanner scanner);
}
//Interface (IATM) → defines ATM operations (blueprint).

//Implementation (ATM) → connects to MySQL DB, executes queries.

//Main (ATM_main) → menu loop, takes user input, calls ATM methods through interface reference (IATM atm = new ATM();).

// Custom Exception (InvalidChoiceException) → handles wrong menu options gracefully.