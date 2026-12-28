class StaticVar
{
    static String college = "PREC loni"; //static variable
    String name;                         //instance variable

    void show()
	{
        System.out.println(name + " studies at " + college);
    }
}

class InstanceVar
{
    public static void main(String[] args)
	{
        StaticVar s1 = new StaticVar(); // 1st student(instance variable)
        s1.name = "Sarthak";

        StaticVar s2 = new StaticVar(); // 2nd student
        s2.name = "Krishna";

        s1.show(); // Sarthak studies at PREC loni
        s2.show(); // Krishna studies at PREC loni
    }
}
