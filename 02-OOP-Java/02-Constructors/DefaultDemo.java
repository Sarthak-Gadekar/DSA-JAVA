class DefaultDemo
{
	DefaultDemo()	//default construtor
	{
		int roll=30;
		String name = "Sarthak";
		System.out.println("Name :" +name + "\nRollno:" + roll);
	}
	public static void main(String arg[])
	{
		// Creating an object automatically calls the constructor
		
		DefaultDemo d1 = new DefaultDemo();
	}
}
