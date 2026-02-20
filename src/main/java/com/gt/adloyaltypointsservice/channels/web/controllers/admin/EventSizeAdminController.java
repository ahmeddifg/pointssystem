package com.gt.adloyaltypointsservice.channels.web.controllers.admin;


import com.gt.adloyaltypointsservice.application.commands.admin.eventsize.EventSizeCommandHandler;
import com.gt.adloyaltypointsservice.application.queries.admin.eventsize.EventSizeQuery;
import com.gt.adloyaltypointsservice.channels.web.request.CreateEventSizeRequest;
import com.gt.adloyaltypointsservice.channels.web.request.UpdateEventSizeRequest;
import com.gt.adloyaltypointsservice.channels.web.response.EventSizeResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/admin/v1/event-sizes")
@RestController
public class EventSizeAdminController {

    private final EventSizeQuery eventSizeQuery;
    private final EventSizeCommandHandler eventSizeCommandHandler;

    public EventSizeAdminController(EventSizeQuery eventSizeQuery, EventSizeCommandHandler eventSizeCommandHandler) {
        this.eventSizeQuery = eventSizeQuery;
        this.eventSizeCommandHandler = eventSizeCommandHandler;
    }

    @GetMapping
    public ResponseEntity<List<EventSizeResponse>> getAllEventSizes() {
        return ResponseEntity.ok(this.eventSizeQuery.getAllEventSizes().stream().
                map(ob -> new EventSizeResponse(ob.eventSizeId(), ob.eventSizeName())).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventSizeResponse> getEventSize(@PathVariable(required = true) long id) {
        return ResponseEntity.ok(EventSizeResponse.fromModel(this.eventSizeQuery.getEventSize(id)));
    }

    @PostMapping()
    public ResponseEntity<EventSizeResponse> createEventSize(@Valid @RequestBody CreateEventSizeRequest createEventSizeRequest) {
        return ResponseEntity.ok(EventSizeResponse.fromModel(eventSizeCommandHandler.createEventSize(createEventSizeRequest)));
    }

    @PutMapping()
    public ResponseEntity<EventSizeResponse> updateEventSize(@Valid @RequestBody UpdateEventSizeRequest UpdateEventSizeRequest) {
        return ResponseEntity.ok(EventSizeResponse.fromModel(eventSizeCommandHandler.updateEventSize(UpdateEventSizeRequest)));
    }
}
