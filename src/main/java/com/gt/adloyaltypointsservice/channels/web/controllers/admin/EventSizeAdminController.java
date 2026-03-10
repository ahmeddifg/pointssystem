package com.gt.adloyaltypointsservice.channels.web.controllers.admin;


import com.gt.adloyaltypointsservice.application.commands.admin.eventsize.EventSizeCommandHandler;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateEventSizeCommandDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.UpdateEventSizeCommandDto;
import com.gt.adloyaltypointsservice.application.queries.admin.eventsize.EventSizeQuery;
import com.gt.adloyaltypointsservice.channels.web.request.CreateEventSizeRequest;
import com.gt.adloyaltypointsservice.channels.web.request.UpdateEventSizeRequest;
import com.gt.adloyaltypointsservice.channels.web.response.EventSizeResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpRequest;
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
    public ResponseEntity<List<EventSizeResponse>> getAllEventSizes(HttpServletRequest request) {
        request.getHeaders("*" );
        return ResponseEntity.ok(this.eventSizeQuery.getAllEventSizes().stream().
                map(ob -> new EventSizeResponse(ob.eventSizeId(), ob.eventSizeName())).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventSizeResponse> getEventSize(@PathVariable(required = true) long id) {
        var dto = this.eventSizeQuery.getEventSize(id);
        return ResponseEntity.ok(new EventSizeResponse(dto.eventSizeId(), dto.eventSizeName()));
    }

    @PostMapping()
    public ResponseEntity<EventSizeResponse> createEventSize(@Valid @RequestBody CreateEventSizeRequest createEventSizeRequest) {
        var dto = eventSizeCommandHandler.createEventSize(new CreateEventSizeCommandDto(createEventSizeRequest.eventSizeName()));
        return ResponseEntity.ok(new EventSizeResponse(dto.eventSizeId(), dto.eventSizeName()));
    }

    @PutMapping()
    public ResponseEntity<EventSizeResponse> updateEventSize(@Valid @RequestBody UpdateEventSizeRequest UpdateEventSizeRequest) {
        var dto = eventSizeCommandHandler.updateEventSize(new UpdateEventSizeCommandDto(UpdateEventSizeRequest.eventSizeId(), UpdateEventSizeRequest.eventSizeName()));
        return ResponseEntity.ok(new EventSizeResponse(dto.eventSizeId(), dto.eventSizeName()));
    }
}
