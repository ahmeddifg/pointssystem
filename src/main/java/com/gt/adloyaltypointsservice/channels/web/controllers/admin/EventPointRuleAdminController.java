package com.gt.adloyaltypointsservice.channels.web.controllers.admin;

import com.gt.adloyaltypointsservice.application.commands.admin.eventpointrule.EventPointRuleCommand;
import com.gt.adloyaltypointsservice.application.queries.admin.eventpointrule.EventPointRuleQuery;
import com.gt.adloyaltypointsservice.channels.web.request.CreateEventPointRuleRequest;
import com.gt.adloyaltypointsservice.channels.web.request.UpdateEventPointRuleRequest;
import com.gt.adloyaltypointsservice.channels.web.response.EventPointRuleResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/v1/rules")
public class EventPointRuleAdminController {
   private EventPointRuleQuery eventPointRuleQuery;
   private EventPointRuleCommand eventPointRuleCommand;

    public EventPointRuleAdminController( EventPointRuleQuery eventPointRuleQuery, EventPointRuleCommand eventPointRuleCommand ) {
    this.eventPointRuleCommand=eventPointRuleCommand;
    this.eventPointRuleQuery=eventPointRuleQuery;
    }

    @GetMapping
    public ResponseEntity<List<EventPointRuleResponse>> list() {
        return ResponseEntity.ok(this.eventPointRuleQuery.getAllEventPointRules().stream()
                .map(EventPointRuleResponse::fromModel).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventPointRuleResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(EventPointRuleResponse.fromModel(this.eventPointRuleQuery.getEventPointRuleById(id)));
    }

    @GetMapping("/by-product/{sourceProductId}")
    public ResponseEntity<List<EventPointRuleResponse>> listByProduct(@PathVariable Long sourceProductId) {
        return ResponseEntity.ok(this.eventPointRuleQuery.getEventPointRulesBySourceProductId(sourceProductId).stream()
                .map(EventPointRuleResponse::fromModel).toList());
    }

    @PostMapping
    public ResponseEntity<EventPointRuleResponse> create(@Valid @RequestBody CreateEventPointRuleRequest request) {
        return ResponseEntity.ok(EventPointRuleResponse.fromModel(this.eventPointRuleCommand.createEventPointRule(request)));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EventPointRuleResponse> patch(@PathVariable Long id,
                                                        @Valid @RequestBody UpdateEventPointRuleRequest request) {
        return ResponseEntity.ok(EventPointRuleResponse.fromModel(this.eventPointRuleCommand.updateEventPointRule(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        this.eventPointRuleCommand.deleteEventPointRule(id);
        return ResponseEntity.noContent().build();
    }
}
