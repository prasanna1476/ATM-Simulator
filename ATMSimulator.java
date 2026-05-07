import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Account
{
private String accountNumber;
private String pin;
private double balance;
private List<String> transactionHistory;
public Account(String accountNumber, String pin)
{
this.accountNumber = accountNumber;
this.pin = pin;
this.balance = 0.0;
this.transactionHistory = new ArrayList<>();
}
public String getAccountNumber()
{
return accountNumber;
}
public boolean validatePin(String pin)
{
return this.pin.equals(pin);
}
public double getBalance()
{
return balance;
}
public void deposit(double amount)
{
if (amount > 0)
{
balance += amount;
transactionHistory.add("Deposited: $" + amount);
}
}
public boolean withdraw(double amount)
{
if (amount > 0 && amount <= balance)
{
balance -= amount;
transactionHistory.add("Withdrew: $" + amount);
return true;
}
return false;
}
public List<String> getTransactionHistory()
{
return transactionHistory;
}
}
public class ATMSimulator
{
private static List<Account> accounts = new ArrayList<>();
private static Scanner scanner = new Scanner(System.in);
public static void main(String[] args)
{
initializeAccounts();
Account currentAccount = null;
System.out.println("Welcome to the ATM Simulator");
while (currentAccount == null)
{
currentAccount = authenticateUser ();
}
int choice;
do
{
System.out.println("\nATM Menu:");
System.out.println("1. Check Balance");
System.out.println("2. Deposit");
System.out.println("3. Withdraw");
System.out.println("4. Transaction History");
System.out.println("5. Exit");
System.out.print("Choose an option: ");
choice = scanner.nextInt();
switch (choice)
{
case 1:
System.out.printf("Your current balance is: $%.2f%n", currentAccount.getBalance());
break;
case 2:
System.out.print("Enter amount to deposit: ");
double depositAmount = scanner.nextDouble();
currentAccount.deposit(depositAmount);
System.out.printf("You have deposited: $%.2f%n", depositAmount);
break;
case 3:
System.out.print("Enter amount to withdraw: ");
double withdrawAmount = scanner.nextDouble();
if (currentAccount.withdraw(withdrawAmount))
{
System.out.printf("You have withdrawn: $%.2f%n", withdrawAmount);
}
else
{
System.out.println("Insufficient funds or invalid amount.");
}
break;
case 4:
System.out.println("Transaction History:");
for (String transaction : currentAccount.getTransactionHistory())
{
System.out.println(transaction);
}
break;
case 5:
System.out.println("Thank you for using the ATM. Goodbye!");
break;
default:
System.out.println("Invalid choice. Please try again.");
}
} while (choice != 5);
}
private static void initializeAccounts()
{
accounts.add(new Account("123456", "1234"));
accounts.add(new Account("654321", "4321"));
}
private static Account authenticateUser ()
{
System.out.print("Enter account number: ");
String accountNumber = scanner.next();
System.out.print("Enter PIN: ");
String pin = scanner.next();
for (Account account : accounts)
{
if (account.getAccountNumber().equals(accountNumber) && account.validatePin(pin)) {
System.out.println("Authentication successful.");
return account;
}
}
System.out.println("Authentication failed. Please try again.");
return null;
}
}