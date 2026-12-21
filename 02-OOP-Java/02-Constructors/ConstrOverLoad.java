class ConstrOverLoad
{
	ConstrOverLoad()
	{
		{ System.out.println("Welcome to PREC");}
	}
	ConstrOverLoad(int x)
	{
		{ System.out.println("Integer = "+x);}
	}
	ConstrOverLoad(String s, int b)
	{
		{ System.out.println("Name ="+s+ "/n Age "+b);}
	}
	public static void main(String arg[])
	{
		ConstrOverLoad c1 = new ConstrOverLoad();
		new ConstrOverLoad(100);
		new ConstrOverLoad("Sarthak" , 19);
	}
}