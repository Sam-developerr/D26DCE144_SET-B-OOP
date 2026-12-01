public class MiniBank
{
    public static void main(String[] args)
    {
        // Customers
        Customer c1 = new Customer("Rahul", "rahul@gmail.com", "9876543210");
        Customer c2 = new Customer("Priya", "priya@gmail.com", "9876501234");
        Customer c3 = new Customer("Amit", "amit@gmail.com", "9999999999");

        // Accounts
        Account[] accounts = new Account[3];

        accounts[0] = new Account(c1.getName(), 5000);
        accounts[1] = new Account(c2.getName());
        accounts[2] = new Account(c3.getName(), 10000);

        // Transactions
        accounts[0].deposit(1000);
        accounts[0].withdraw(2000);

        accounts[1].deposit(3000);
        accounts[1].withdraw(500);

        accounts[2].deposit(2000);

        boolean status = accounts[2].withdraw(15000);

        if(status)
        {
            System.out.println("Withdrawal Successful");
        }
        else
        {
            System.out.println("Insufficient Balance");
        }

        System.out.println("\n------ Account Details ------");

        for(Account acc : accounts)
        {
            System.out.println("-----------------------------");
            System.out.println("Account No : " + acc.getAccountNumber());
            System.out.println("Owner Name : " + acc.getOwnerName());
            System.out.println("Balance    : ₹" + acc.getBalance());
            System.out.println("Active     : " + acc.isActive());
        }
    }
}