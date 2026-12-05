import java.util.Scanner;

class StringLowercase 
{
    public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any string to convert in Lowercase: ");
        String str = sc.nextLine();
		
        // Convert to lowercase
        System.out.println("Lowercase: " + str.toLowerCase());
    }
}