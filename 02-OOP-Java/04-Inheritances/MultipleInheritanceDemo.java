// Multiple Inheritance achieve through Interface

// First parent interface
interface Camera
{ void takePhoto();}

// Second parent interface
interface MusicPlayer
{ void playMusic();}

// Child class implementing both interfaces
class SmartPhone implements Camera, MusicPlayer
{
    public void takePhoto()
	{ 
		System.out.println("Taking a photo...");
	}
	
	public void playMusic()
	{
        System.out.println("Playing music...");
    }
}

class MultipleInheritanceDemo
{
    public static void main(String[] args)
	{
        SmartPhone phone = new SmartPhone();
        
        phone.takePhoto(); // From Camera
        phone.playMusic(); // From MusicPlayer
    }
}
