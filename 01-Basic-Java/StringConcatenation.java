import java.util.Scanner;

class StringConcatenation
{
    public static void main(String[] args)
	{	
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter First string: ");
        String first = sc.nextLine();
		System.out.print("Enter Second string: ");
        String second = sc.nextLine();

        // Join two strings
        System.out.println("Concatenation: " + first.concat(second));

    }
}