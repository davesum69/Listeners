package org.example.listeners.listeners;

import org.example.listeners.events.FetchEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class AppEventListener {
    @EventListener
    public void eventListener(FetchEvent e){
        System.out.println("FETCH PUBLISHED >>> "+e.getLocalDateTime());
    }
}
