// Demonstrates 'super' to call parent constructor and overridden parent method

class Person
{
    String name;

    Person(String name)
	{
        this.name = name;
    }

    void greet()
	{
        System.out.println("Hello from Person: " + name);
    }
}

class Developer extends Person
{
    String language;

    Developer(String name, String language)
	{
        super(name); // Must be the first statement; calls Person(name)
        this.language = language;
    }


    void greet()
	{
        super.greet(); // Calls Person's greet()
        System.out.println("Coding in: " + language);
    }
}

class SuperKeywordDemo
{
    public static void main(String[] args)
	{
        Developer dev = new Developer("Sarthak", "Java");
        dev.greet();
    }
}
