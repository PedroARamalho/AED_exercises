
public class ComposeB implements ICompose {
	public String compose(long seed, int noChords, Chords[] progression) {
		int progIdx = 0;
		int octave = 4;
		while (true) { 
			int duration = (int) Math.pow(2, (seed % 3)+1);
			seed = seed / 3;
			chord = progression[progIdx];
			if (++progIdx >= noChords) progIdx = 0;
}    		
		int noNotes = (int) seed % 4;
		for (int i = 0; i < noNotes; ++i) {
			if(seed < 10) { return;}
			int noteIdx = (int) seed % 7;
			int duration = (int) Math.pow(2, (seed % 3)+1));
			seed = seed / 3;
			Notes[] note = notes[noteIdx];
		}
	}
}
