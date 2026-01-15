import java.util.Scanner;

public abstract class Strategy {
	// 1
	Scale a = null;
	public void create_scale() {
		Scanner sc = new Scanner(System.in);
		long seed = sc.nextLong();
		sc.close();
		int quality = (int) seed % 2;
		int scaleIdx = (int) seed % 12;
		seed = seed / 3;
		this.a = CircleOfFifths.getScale(scaleIdx, quality);
		System.out.println();
	}

	public Notes[] get_notes() {
			return this.a.get_notes();
}

	public Chords[] get_chords() {
			return this.a.get_chords();
		}

	public Chords get_progression(long seed) {
		int noChords = (int) (seed % 3) + 3;
		Chords[] progression = null;
		for (int i = 0; i < noChords; i++) {
			int chordIdx = (int) seed % 7;
			seed = seed / 3;
			progression[i] = this.a.get_chords([chordIdx]);
		}
	}
}
