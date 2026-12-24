// Encapsulation: The process of wrapping data and methods together

class Account
{
    private String accHolder;
    private double balance;

    public Account(String accHolder, double iniBalance)
	{
        this.accHolder = accHolder;
        if (iniBalance >= 0)
		{
            this.balance = iniBalance;
        }
    }

    // Getter
	double getBalance()
	{
        return balance;
    }

    // Controlled Setter / Mutator with validation
	void deposit(double amount)
	{
        if (amount > 0)
		{
            balance += amount;
            System.out.println("Deposited :" + amount);
        }
		else
		{
            System.out.println("Invalid deposit amount.");
        }
    }
	void withdraw(double amount)
	{
        if (amount > 0 && amount <= balance)
		{
            balance -= amount;
            System.out.println("Withdrew :" + amount);
        } else
		{
            System.out.println("Insufficient balance or invalid amount.");
        }
    }
}

class BankAccount
{
    public static void main(String[] args)
	{
        Account acc = new Account("Vikram", 1000.0);
        // acc.balance = 50000; -> Compile error! Data is safely hidden.

        acc.deposit(500);
        acc.withdraw(300);
        acc.withdraw(2000); // Blocked by validation
        System.out.println("Final Balance:" + acc.getBalance());
    }
}
