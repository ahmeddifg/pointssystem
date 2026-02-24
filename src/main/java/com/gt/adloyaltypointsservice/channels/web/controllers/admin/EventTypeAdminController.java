package com.gt.adloyaltypointsservice.channels.web.controllers.admin;

import com.gt.adloyaltypointsservice.application.commands.admin.eventtype.EventTypeCommand;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateEventTypeCommandDto;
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
                .map(dto -> new EventTypeResponse(dto.eventTypeId(), dto.sourceProductId(), dto.eventName())).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventTypeResponse> getById(@PathVariable Long id) {
        var dto = this.eventTypeQuery.getEventTypeBytId(id);
        return ResponseEntity.ok(new EventTypeResponse(dto.eventTypeId(), dto.sourceProductId(), dto.eventName()));
    }

    @GetMapping("/by-product/{sourceProductId}")
    public ResponseEntity<List<EventTypeResponse>> listByProduct(@PathVariable Long sourceProductId) {
        return ResponseEntity.ok(this.eventTypeQuery.getEventTypesByProductId(sourceProductId).stream()
                .map(dto -> new EventTypeResponse(dto.eventTypeId(), dto.sourceProductId(), dto.eventName())).toList());
    }

    @PostMapping
    public ResponseEntity<EventTypeResponse> create(@Valid @RequestBody CreateEventTypeRequest request) {
        var dto = this.eventTypeCommand.createEventType(new CreateEventTypeCommandDto(request.sourceProductId(), request.eventName()));
        return ResponseEntity.ok(new EventTypeResponse(dto.eventTypeId(), dto.sourceProductId(), dto.eventName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventTypeResponse> update(@PathVariable Long id,
                                                    @Valid @RequestBody CreateEventTypeRequest request) {
        var dto = this.eventTypeCommand.updateEventType(id, new CreateEventTypeCommandDto(request.sourceProductId(), request.eventName()));
        return ResponseEntity.ok(new EventTypeResponse(dto.eventTypeId(), dto.sourceProductId(), dto.eventName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        this.eventTypeCommand.deleteEventType(id);
        return ResponseEntity.noContent().build();
    }
}
