import java.util.Scanner;

public class StringEquals
{
    public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any string to check Equality: ");
        String str1 = sc.nextLine();

        // Check equality
		System.out.print("Enter second string to check Equality with first String: ");
		String str2 = sc.nextLine();
        System.out.println("Equals: " + str1.equals(str2));

    }
}