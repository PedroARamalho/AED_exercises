
public class Chords {
	private final String root;
	private final String quality;
	private final int octave;
	private final int duration;

	public Chords(String root, String quality, int octave, int duration) {
		this.root = root;
		this.quality = quality;
		this.octave = octave;
		this.duration = duration;
	}

	public String get_root() {
		return this.root;
	}

	public String get_quality() {
		return this.quality;
	}

	public int get_octave() {
		return this.octave;
	}

	public int duration() {
		return this.duration;
	}
}
