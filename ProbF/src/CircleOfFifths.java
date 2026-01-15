
public class CircleOfFifths {
	public static final int[] major = { 0, 2, 4, 11, 1, 3, 5 };
	public static final int[] minor = { 0, 2, 9, 11, 1, 8, 10 };

	public static final String[] Fifths = { "C", "G", "D", "A", "E", "B", "F#", "C#", "G#", "D#", "A#", "F" };

	public static final String[] Chromatic = { "C", "C#", "D", "D#", "E", "E#", "F", "F#", "G", "G#", "A", "A#", "B",
			"B#" };

	public static final String[] MajorChords = { "M", "m", "m", "M", "M", "n", "o" };
	public static final String[] MinorChords = { "m", "o", "M", "m", "m", "M", "M" };

	public static Scale getScale(int scaleIdx, int quality) {
		if (quality == 0) {
			String tonic = Chromatic[scaleIdx] + MinorChords[1];
			return new Scale(quality, tonic, null, null);
		} else {
			String tonic = Chromatic[scaleIdx] + MajorChords[1];
			return new Scale(quality, tonic, null, null);
		}
	}

	public static Scale scaleNotes(int scaleIdx, int quality, int octave, int duration) {
		Scale result = new Scale(0, null, null, null);
		Notes[] total = new Notes[7];
		if (quality == 0) {
			for (int i = 0; i < 8; i++) {
				String temp = Fifths[scaleIdx + minor[i]];
				Notes x = new Notes(temp, octave, duration);
				total[i] = x;
			}
		} else {
			for (int i = 0; i < 8; i++) {
				String temp = Fifths[scaleIdx + major[i]];
				Notes x = new Notes(temp, octave, duration);
				total[i] = x;
			}
		}
		result = new Scale(quality, null, null, total);
		return result;
	}

	public Chords[] scaleChords(int quality, Scale scale) {
		Notes[] k = scale.get_notes();
		Chords[] chords = new Chords[7];
		if (quality == 0) {
			for (int i = 0; i < 8; i++) {
				chords[i] = new Chords(k[i].get_pclass(), MinorChords[i], 0, 0);
			}
		} else {
			for (int i = 0; i < 8; i++) {
				chords[i] = new Chords(k[i].get_pclass(), MajorChords[i], 0, 0);
			}
		}
		return chords;
	}
}
