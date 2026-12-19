class CopyConstrDemo
{	
	String name;
	int age;
	
	// Parametric Constsuctor
		
	CopyConstrDemo(String n, int a)
	{
		this.name = n;
		this.age = a;
	}
	
	// Copy Constsuctor
	
	CopyConstrDemo(CopyConstrDemo c1)
	{
		this.name = c1.name;
		this.age = c1.age;
	}
		
	void display()
	{
		System.out.println("Name of Student :"+name);
		System.out.println("Name of Age :"+age);			
	}
	
	public static void main(String arg[])
	{
		CopyConstrDemo c1 = new CopyConstrDemo("Sarthak",30);
		CopyConstrDemo c2 = new CopyConstrDemo(c1);
		
		c1.display();
		c2.display();
	}    
}