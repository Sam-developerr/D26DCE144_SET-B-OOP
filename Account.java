public class Account
{
    private final String accountNumber;
    private String ownerName;
    private long balance;
    private boolean active;

    private static long accountCounter = 1;

    private static String generateAccountNumber()
    {
        return String.format("AC%04d", accountCounter++);
    }

    // Constructor with opening balance
    public Account(String ownerName, long balance)
    {
        this.accountNumber = generateAccountNumber();
        this.ownerName = ownerName;
        this.balance = balance;
        this.active = true;
    }

    // Constructor with zero balance
    public Account(String ownerName)
    {
        this(ownerName, 0);
    }

    public void deposit(long amount)
    {
        if(amount > 0)
        {
            balance = balance + amount;
        }
    }

    public boolean withdraw(long amount)
    {
        if(amount <= balance)
        {
            balance = balance - amount;
            return true;
        }
        else
        {
            return false;
        }
    }

    public String getAccountNumber()
    {
        return accountNumber;
    }

    public String getOwnerName()
    {
        return ownerName;
    }

    public long getBalance()
    {
        return balance;
    }

    public boolean isActive()
    {
        return active;
    }
}