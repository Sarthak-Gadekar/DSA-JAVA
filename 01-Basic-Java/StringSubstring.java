import java.util.Scanner;

class StringSubstring
{
    public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any string & gets it's substring : ");
		
        String str = sc.nextLine();
        // Extract part of string
        System.out.println("Substring: " + str.substring(0, 5));

    }
}