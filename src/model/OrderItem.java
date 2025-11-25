package model;

import command.Command;

public class OrderItem {
    public enum ItemStatus { PENDING, PREPARING, COMPLETED, CANCELLED }

    private final Command command;
    private final String description;
    private ItemStatus status = ItemStatus.PENDING;

    public OrderItem(Command command, String description) {
        this.command = command;
        this.description = description;
    }

    public Command getCommand() { return command; }
    public String getDescription() { return description; }
    public synchronized ItemStatus getStatus() { return status; }
    public synchronized void setStatus(ItemStatus status) { this.status = status; }
    public void cancel() { command.cancel(); setStatus(ItemStatus.CANCELLED); }
}
