//HierarchicalInheritance: One Parent -> Multiple Children

class Shape
{
    void show()
	{
        System.out.println("This is a geometric shape.");
    }
}

class Circle extends Shape
{
    void drawCircle()
	{
        System.out.println("Drawing a Circle.");
    }
}

class Triangle extends Shape
{
    void drawTriangle()
	{
        System.out.println("Drawing a Triangle.");
    }
}

class HierarchicalInheritance
{
    public static void main(String[] args)
	{
        Circle c = new Circle();
        c.show();
        c.drawCircle();

        Triangle t = new Triangle();
        t.show();
        t.drawTriangle();
    }
}
