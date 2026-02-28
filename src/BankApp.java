
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class LimitExceededException extends Exception {
    public LimitExceededException(String message) {
        super(message);
    }
}

class AccountInactiveException extends Exception {
    public AccountInactiveException(String message) {
        super(message);
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankAccount {

    private double balance;
    private boolean isActive;

    public BankAccount(double balance, boolean isActive) {
        this.balance = balance;
        this.isActive = isActive;
    }

    // Main withdrawal method (declaring exceptions)
    public void withdraw(double amount)
            throws InvalidAmountException,
            LimitExceededException,
            AccountInactiveException,
            InsufficientBalanceException {

        validateAmount(amount);
        validateAccountStatus();
        validateBalance(amount);

        balance -= amount;
        System.out.println("Withdrawal Successful! Remaining Balance: ₹" + balance);
    }



    private void validateAmount(double amount)
            throws InvalidAmountException, LimitExceededException {

        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be greater than zero.");
        }

        if (amount > 50000) {
            throw new LimitExceededException("Withdrawal amount exceeds ₹50,000 limit.");
        }
    }

    private void validateAccountStatus()
            throws AccountInactiveException {

        if (!isActive) {
            throw new AccountInactiveException("Account is inactive.");
        }
    }

    private void validateBalance(double amount)
            throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient account balance.");
        }
    }
}

public class BankApp {

    public static void main(String[] args) {

        BankAccount account = new BankAccount(40000, true);

        try {
            account.withdraw(60000);  // Change value to test different cases
        }

        // Multi-catch block
        catch (InvalidAmountException |
               LimitExceededException |
               AccountInactiveException |
               InsufficientBalanceException e) {

            System.out.println("Transaction Failed: " + e.getMessage());
        }

        finally {
            System.out.println("Transaction Process Completed.");
        }
    }
}