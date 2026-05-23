package org.bukkit.event;

public abstract class Event {
    private String name;
    private final boolean async;

    public Event() { this(false); }
    public Event(boolean async) { this.async = async; }

    public String getEventName() {
        if (name == null) name = getClass().getSimpleName();
        return name;
    }

    public boolean isAsynchronous() { return async; }

    public abstract HandlerList getHandlers();
}
