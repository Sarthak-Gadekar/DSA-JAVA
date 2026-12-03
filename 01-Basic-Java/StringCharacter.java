import java.util.Scanner;

class StringCharacter 
{
    public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
  
		System.out.print("Enter any string & get character at particular index: ");
        String str = sc.nextLine();

        // Get character at index
        System.out.println("Character: " + str.charAt(3));
    }
}