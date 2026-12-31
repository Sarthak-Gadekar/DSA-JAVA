//HierarchicalInheritance: One Parent -> Multiple Children

class StudentHierarI
{
    void show()
	{
        System.out.println("Faculty Student");
    }

static class Science extends StudentHierarI
{
    void display()
	{
        System.out.println("Science Branch Student");
    }
}

static class Commerce extends StudentHierarI
{
    void put()
	{
        System.out.println("Commerce Branch Student");
    }
}

static class Arts extends StudentHierarI
{
    void faculty()
	{
        System.out.println("Arts Branch Student");
    }
}
    public static void main(String[] args)
	{
        StudentHierarI st = new StudentHierarI();
        Science sc = new Science();
		Commerce cm = new Commerce();
		Arts ar = new Arts();
        
		st.show();
		sc.display();
		cm.put();
		ar.faculty();
    }
}
