class User
{
    // 1. Private variable: hidden from direct access
    private String password;

    // 2. Setter: saves password only if it has 6 or more characters
	
	void setPassword(String password)
	{    
		if (password.length() >= 6)
		{
            this.password = password;
		}
    }
	
    // 3. Getter: safely returns the saved password
   
   public String getPassword()
   { return password; }
}

class EncapDemo
{
    public static void main(String[] args) 
	{
        User u = new User();
        u.setPassword("java123"); // Valid length, gets saved
        u.setPassword("123");     // Too short, ignored
        System.out.println(u.getPassword()); // Output: java123
    }
}
