class Calculate 
{
    // Adds two integers
    int add(int a, int b)
	{
        return a + b;
    }

    // Adds three integers
    int add(int a, int b, int c)
	{
        return a + b + c;
    }
}

class CompileTimeDemo1
{
    public static void main(String[] args)
	{
        Calculator calc = new Calculator();
        System.out.println("Sum of 2 numbers: " + calc.add(15, 30));
        System.out.println("Sum of 3 numbers: " + calc.add(12, 24, 36));
    }
}
