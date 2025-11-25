package command;

public interface Command {
    void execute();
    void cancel();
    String getDescription();
    boolean isCancelled();
}
