import java.util.Scanner;

class StringLength 
{ 
    public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter any string to calculate it's length: ");
	    String str = sc.nextLine();
		
		// Finding length of given String
        System.out.println("Length: " + str.length());
    }
}