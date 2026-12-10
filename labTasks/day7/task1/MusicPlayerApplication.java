package day7.task1;

public class MusicPlayerApplication {

	String songName;

	public MusicPlayerApplication(String songName) {
		super();
		this.songName = songName;
		
		System.out.println("Song variable initialized");
	}
	
	public void inIt()
	{
		System.out.println("Music Player is Initialised");
	}
	
	public void playSong()
	{
		System.out.println("Song is playing");
	}
	
	public void destroy()
	{
		System.out.println("Music Player Resources Relesed");
	}

	
}
