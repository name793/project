package ATM_Project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ATM {

    // Method to get DB connection
    public Connection getDBConnection() {
        String url = "jdbc:mysql://localhost:3306/atm_project";  // Add your database URL here
        String user = "root";
        String password = "root";
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }

    // Method to create a new account
    //create an account--take data from user and store it in db-insert option
    //accno, name, pin, balance
    public void createAccount(Scanner scanner) {
        Connection connection = getDBConnection();

        if (connection != null) {
            try {
            	//dynamic dilema thats y used preparedStatement
                PreparedStatement prepareStatement = connection.prepareStatement("INSERT INTO account VALUES (?, ?, ?, ?)");

                System.out.println("Enter Accno:");
                String accno = scanner.next();

                System.out.println("Enter Name:");
                String name = scanner.next();

                System.out.println("Set 4 digit pin:");
                int pin = scanner.nextInt();

                // Set values to prepared statement
                //set the data to delimeters
                prepareStatement.setString(1, accno);
                prepareStatement.setString(2, name);
                prepareStatement.setInt(3, pin);
                prepareStatement.setDouble(4, 0.0); // initial balance is 0.0

                //execute the queries 
                int rowsInserted = prepareStatement.executeUpdate(); //return
                if (rowsInserted > 0) {//data is inserted-account is created {
                    System.out.println("Account created successfully!");
                } else {
                    System.out.println("Account creation failed.");
                }

                // Close resources
                prepareStatement.close();
                connection.close();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }  
            /*
             * amount
             *  verify account? accno and pin
             */
            
            public void deposit(Scanner scanner) {
            	Connection connection=getDBConnection();
            	System.out.println("enter amount to be deposited:");
            	double amount=scanner.nextDouble();
            	System.out.println("enter accno");
            	String accountNumber=scanner.next();
            	System.out.println("enter pin");
            	int pin=scanner.nextInt();
            	try {
            		String query="UPDATE account SET balance=balance+? where account_number=? and pin=?";
            		PreparedStatement prepareStatement=connection.prepareStatement(query);
            		prepareStatement.setDouble(1, amount);
            		prepareStatement.setString(2, accountNumber);
            		prepareStatement.setInt(3, pin);
            		
            		int row=prepareStatement.executeUpdate();
            		if(row!=0) {
            			System.out.println("Amount DEPOSITED SUCCESSFULLY");
            		}
            		else{
            			System.out.println("AccounT NUMBER OR PIN is INCORRECT");
            		}
            		connection.close();
            	}catch(SQLException e) {
            		e.printStackTrace();
            	}
            	}
            
            /*
             * 
             * withdraw amount
             * verify? accno and pin
             * verify balance?
             * balance=0
             * amount=200
             * balance should  not be lesser than amount
             */
            
            public void withdraw(Scanner scanner) {
            	Connection connection=getDBConnection();
            	System.out.println("enter amount to withdraw:");
            	double withdrawAmount=scanner.nextDouble();
            	System.out.println("enter accno");
            	String accountNumber=scanner.next();
            	System.out.println("enter pin");
            	int pin=scanner.nextInt();
            	try {
            	//fetch current balance
            	String fetchBalanceQuery="SELECT balance FROM account where account_number=? and pin=?";
            	
					PreparedStatement prepareStatement = connection.prepareStatement(fetchBalanceQuery);
					prepareStatement.setString(1, accountNumber);
            		prepareStatement.setInt(2, pin);
            		
            		ResultSet resultSet=prepareStatement.executeQuery();
            		if(resultSet.next()) { //checking data is present in result set or not
            		double currentBalance=resultSet.getDouble("balance"); //column name
            		if(currentBalance>=withdrawAmount) {
            			//perform withdraw operation
            			String withdrawQuery="UPDATE account SET balance=balance-? where account_number=? and pin=?";
            			PreparedStatement prepareStatement2 = connection.prepareStatement(withdrawQuery);
            			prepareStatement2.setDouble(1, withdrawAmount);
                		prepareStatement2.setString(2, accountNumber);
                		prepareStatement2.setInt(3, pin);
                		
                		prepareStatement2.executeUpdate();
                		System.out.println("WITHDRAW SUCCESSFUL....REMAINING BALANCE IS: "+(currentBalance-withdrawAmount));
            		}
            		else {
            			System.out.println("INSUFFICIENT BALANCE..");
            		}
            	}
            		else {
            			System.out.println("ACCOUNT NUMBER OR PIN IS INCORRECT..");
            		}
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
            }
            
            public void checkBalance(Scanner scanner) {
            	Connection connection=getDBConnection();
            	System.out.println("Enter Accno:");
            	String accountNumber=scanner.next();
            	System.out.println("enter pin: ");
            	int pin=scanner.nextInt();
            	try {
            		//fetch current balance
            		String fetchBalanceQuery="SELECT balance FROM account where account_number=? and pin=?";
            		PreparedStatement prepareStatement=connection.prepareStatement(fetchBalanceQuery);
            		prepareStatement.setString(1, accountNumber);
            		prepareStatement.setInt(2, pin);
            		
            		ResultSet resultSet=prepareStatement.executeQuery();
            		if(resultSet.next()) {
            			double currentBalance=resultSet.getDouble("balance"); //column name
            			System.out.println("Current Balance is:"+currentBalance);
            		}
            		else {
            			System.out.println("ACCOUNT NUMBER OR PIN IS INCORRECT...");
            		}
            	}catch(SQLException e) {
            		e.printStackTrace();
            	}
            }
    }

/* ATM Class

This is the real implementation.

It handles database operations (using JDBC):

createAccount() → inserts new account into the database (INSERT INTO account ...).

deposit() → increases balance (UPDATE account SET balance = balance + ?).

withdraw() → checks balance, then subtracts money if sufficient funds.

checkBalance() → fetches balance from DB and prints it.*/
