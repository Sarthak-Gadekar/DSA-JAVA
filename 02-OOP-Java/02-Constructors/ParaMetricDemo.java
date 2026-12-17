class ParaMetricDemo
{
	ParaMetricDemo(int a, int b)	//Parameterized construtor
	{
		int marks=a+b;
		String name = "Sarthak";
		System.out.println("Name :" +name + "\nMarks:" + marks);
	}
	public static void main(String arg[])
	{
		// Creating an object automatically calls the constructor
		
		ParaMetricDemo d1 = new ParaMetricDemo(50,38);
	}
}