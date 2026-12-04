import java.util.Scanner;

class StringUppercase 
{
    public static void main(String[] args)
	{ 
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any string to convert into Uppercase: ");
		String str = sc.nextLine();
		
		// Convert to uppercase
        System.out.println("Uppercase: " + str.toUpperCase());
    }
}