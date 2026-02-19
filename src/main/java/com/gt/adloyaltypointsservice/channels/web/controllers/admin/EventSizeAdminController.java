package com.gt.adloyaltypointsservice.channels.web.controllers.admin;


import com.gt.adloyaltypointsservice.application.queries.eventsize.EventSizeQuery;
import com.gt.adloyaltypointsservice.channels.web.response.EventSizeResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/admin/v1/event-sizes")
@RestController
public class EventSizeAdminController {

    private final EventSizeQuery eventSizeQuery;

    public EventSizeAdminController(EventSizeQuery eventSizeQuery){
        this.eventSizeQuery=eventSizeQuery;
    }

    @GetMapping
    public ResponseEntity<List<EventSizeResponse>> getAllEventSizes() {
     return ResponseEntity.ok(this.eventSizeQuery.getAllEventSizes().stream().
             map(ob->new EventSizeResponse(ob.getEventSizeId(),ob.getEventSizeName())).toList()) ;
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventSizeResponse> getEventSize(@PathVariable(required = true) long id) {
        return ResponseEntity.ok(EventSizeResponse.fromModel(this.eventSizeQuery.getEventSize(id))) ;
    }
}
