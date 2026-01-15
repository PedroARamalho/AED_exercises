
public class Scale {
	private int quality;
	private String tonic;
	private Chords[] chords;
	private Notes[] notes;

	public Scale(int quality, String tonic, Chords[] chords, Notes[] notes) {
		this.quality = quality;
		this.tonic = tonic;
		this.chords = chords;
		this.notes = notes;
		}

	public String get_tonic() {
		return this.tonic;
	}

	public int get_quality() {
		return this.quality;
	}
	public Chords[] get_chords() {
		return this.chords;
	}
	public Notes[] get_notes() {
		return this.notes;
	}
}
