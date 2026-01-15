
public class ComposeA implements ICompose {
	public String compose(long seed, int noChords, Chords[] progression) {
		int progIdx = 0;
		int octave = 4;
		while (true) {
			if (seed < 10) {return ;}
			int duration;
			duration = (int) Math.pow(2, (seed % 3) + 1);
			seed = seed / 3;
			new String[] chords = progression[progIdx];
			if (++progIdx >= noChords)
				progIdx = 0;
			System.out.println();
		}
	}
}
