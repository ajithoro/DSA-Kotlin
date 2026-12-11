package notes.design_patterns.book_head_first_java_codes.command.undo;

public interface Command {
	public void execute();
	public void undo();
}
