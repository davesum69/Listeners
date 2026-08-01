package org.example.listeners.controllers;

import org.example.listeners.events.FetchEvent;
import org.example.listeners.listeners.AppEventListener;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.io.StringReader;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/v1")
public class EventsController {

    private final ApplicationEventPublisher appEventPublisher;

    public EventsController(ApplicationEventPublisher applicationEventPublisher){
        this.appEventPublisher = applicationEventPublisher;
    }

    @GetMapping(path = "/allItems")
    public ResponseEntity<List<String>> getAll(){
        List<String> aItems = Arrays.asList("A","B","C");
        FetchEvent fe = new FetchEvent(LocalDateTime.now());
        appEventPublisher.publishEvent(fe);
        return new ResponseEntity<>(aItems, HttpStatusCode.valueOf(200));
    }
}
