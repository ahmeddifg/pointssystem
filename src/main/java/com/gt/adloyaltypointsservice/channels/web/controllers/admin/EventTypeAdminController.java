package com.gt.adloyaltypointsservice.channels.web.controllers.admin;

import com.gt.adloyaltypointsservice.application.commands.admin.eventtype.EventTypeCommand;
import com.gt.adloyaltypointsservice.application.queries.admin.eventtype.EventTypeQuery;
import com.gt.adloyaltypointsservice.channels.web.request.CreateEventTypeRequest;
import com.gt.adloyaltypointsservice.channels.web.response.EventTypeResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/v1/event-types")
public class EventTypeAdminController {

    private final EventTypeQuery eventTypeQuery;
    private final EventTypeCommand eventTypeCommand;

    public EventTypeAdminController(EventTypeQuery eventTypeQuery, EventTypeCommand eventTypeCommand) {
        this.eventTypeQuery = eventTypeQuery;
        this.eventTypeCommand = eventTypeCommand;
    }

    @GetMapping
    public ResponseEntity<List<EventTypeResponse>> list() {
        return ResponseEntity.ok(this.eventTypeQuery.getAllEventTypes().stream()
                .map(EventTypeResponse::fromModel).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventTypeResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(EventTypeResponse.fromModel(this.eventTypeQuery.getEventTypeBytId(id)));
    }

    @GetMapping("/by-product/{sourceProductId}")
    public ResponseEntity<List<EventTypeResponse>> listByProduct(@PathVariable Long sourceProductId) {
        return ResponseEntity.ok(this.eventTypeQuery.getEventTypesByProductId(sourceProductId).stream()
                .map(EventTypeResponse::fromModel).toList());
    }

    @PostMapping
    public ResponseEntity<EventTypeResponse> create(@Valid @RequestBody CreateEventTypeRequest request) {
        return ResponseEntity.ok(EventTypeResponse.fromModel(this.eventTypeCommand.createEventType(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventTypeResponse> update(@PathVariable Long id,
                                                    @Valid @RequestBody CreateEventTypeRequest request) {
        return ResponseEntity.ok(EventTypeResponse.fromModel(this.eventTypeCommand.updateEventType(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        this.eventTypeCommand.deleteEventType(id);
        return ResponseEntity.noContent().build();
    }
}
