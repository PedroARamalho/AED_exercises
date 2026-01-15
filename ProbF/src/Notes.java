
public class Notes {
		private final String pclass;        
	    private final int octave;       
	    private final int duration;
	   
	    public Notes(String pclass, int octave, int duration) {
	        this.pclass   = pclass;
	        this.octave   = octave;
	        this.duration = duration;
	    }
	    
	    public Notes(String pclass) {
	    	this.pclass = pclass;
	    	this.octave = 0;
	    	this.duration = 0;
	    }
	    public String get_pclass() {
	    	return this.pclass;
	    }
	    
	    public int get_octave() {
	    	return this.octave;
	    }
	    
	    public int get_duration() {
	    	return this.duration;
	    }
}
