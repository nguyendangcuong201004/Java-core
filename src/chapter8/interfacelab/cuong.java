package chapter8.interfacelab;

public class cuong {
	public static void main(String[] args) {
		Song s = new Song("Run now", "Son Tung MTP");
		Video v = new Video("Play game BackMyth Wukong", 120);

		Playable[] p = { s, v };

		for (Playable x : p) {
			x.play();
			x.pause();
			System.out.println("------------------------");
		}

	}
}
