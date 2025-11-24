package chapter8.interfacelab;

public class Song implements Playable {
	private String name;
	private String artist;

	public Song(String name, String artist) {
		this.name = name;
		this.artist = artist;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getArtist() {
		return artist;
	}

	public void setArtist(String artist) {
		this.artist = artist;
	}

	@Override
	public void play() {
		System.out.println("Playing song: " + this.name + " by " + this.artist);

	}

	@Override
	public void pause() {
		System.out.println("Pausing song: " + this.name);

	}

}
