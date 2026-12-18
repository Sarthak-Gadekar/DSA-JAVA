// Demonstrates Default and Parameterized Constructors
class Book
{
    String title;
    double price;

    // Default constructor
    Book()
	{
        title = "BalBharti";
        price = 0.0;
    }

    // Parameterized constructor
    Book(String t, double p)
	{
        title = t;
        price = p;
    }

    void showDetails()
	{
        System.out.println("Book: " + title + " | Price: " + price);
    }
}

class BookDemo
{
    public static void main(String[] args)
	{
        Book b1 = new Book();
        Book b2 = new Book("BlackBook", 550.0);

        b1.showDetails();
        b2.showDetails();
    }
}
