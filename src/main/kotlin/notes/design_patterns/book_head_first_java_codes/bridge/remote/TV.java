package notes.design_patterns.book_head_first_java_codes.bridge.remote;

public abstract class TV {
	public abstract void on();
	public abstract void off();
	public abstract void tuneChannel(int channel);
	public abstract int getChannel(); 
}
