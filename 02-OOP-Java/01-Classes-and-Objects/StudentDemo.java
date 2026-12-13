// Demonstrates basic Class (blueprint) and Objects (instances)
class Student
{ 
  String name;
  int rollNo;
  void display()
 { System.out.println("Roll No: " + rollNo + " | Name: " + name); }
}
class StudentDemo
{
  public static void main(String[] args)
{
    // Creating first object
    Student s1 = new Student();
    s1.name = "Sarthak";
    s1.rollNo = 30;

    // Creating second object
    Student s2 = new Student();
    s2.name = "karan";
    s2.rollNo = 31;

    s1.display();
    s2.display();
}
}
