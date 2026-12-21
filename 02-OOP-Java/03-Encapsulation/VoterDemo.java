// Encapsulation: The process of wrapping data and methods together

class Voter
{
    // 1. Private variable: hidden from direct access
	
    private int age;

    // 2. Setter: checks rule before saving data
	
	void setAge(int age)
	{
        if (age >= 18)
		{
            this.age = age;
        }
    }

    // 3. Getter: safely returns the value
	
	int getAge()
	{
        return age;
    }
}
class VoterDemo
{
    public static void main(String[] args)
	{
        Voter v = new Voter();
        v.setAge(20); // Valid age, gets saved
        v.setAge(12); // Invalid age, ignored
        System.out.println(v.getAge()); // Output: 20    
    }
}
