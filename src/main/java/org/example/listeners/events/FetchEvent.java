package org.example.listeners.events;

import java.time.LocalDateTime;

public class FetchEvent {
    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }
    public LocalDateTime localDateTime;
    public FetchEvent(LocalDateTime localDateTime){
        this.localDateTime = localDateTime;
    }
}
