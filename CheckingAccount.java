/*
 * Class: CMSC203
 * Instructor: Grigoriy Grinberg
 * Description: Bank Account Project
 * Due: 04/13/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Print your Name here: Derrick Patterson
 */

public class CheckingAccount extends BankAccount
{
    private static final double FEE = 0.15;

    public CheckingAccount(String name, double amount)
    {
        super(name, amount);
        setAccountNumber(getAccountNumber() + "-10");
    }

    public boolean withdraw(double amount)
    {
        return super.withdraw(amount + FEE);
    }
}