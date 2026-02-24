package com.gt.adloyaltypointsservice.channels.web.controllers.admin;

import com.gt.adloyaltypointsservice.application.commands.admin.eventpointrule.EventPointRuleCommand;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateEventPointRuleCommandDto;
import com.gt.adloyaltypointsservice.application.dto.commanddto.UpdateEventPointRuleCommandDto;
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
                .map(dto -> new EventPointRuleResponse(dto.ruleId(), dto.sourceProductId(), dto.eventSizeId(),
                        dto.eventTypeId(), dto.earnPoints(), dto.burnPoints(), dto.ruleActive(),
                        dto.pointsExpirationDays(), dto.createdBy())).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventPointRuleResponse> getById(@PathVariable Long id) {
        var dto = this.eventPointRuleQuery.getEventPointRuleById(id);
        return ResponseEntity.ok(new EventPointRuleResponse(dto.ruleId(), dto.sourceProductId(), dto.eventSizeId(),
                dto.eventTypeId(), dto.earnPoints(), dto.burnPoints(), dto.ruleActive(),
                dto.pointsExpirationDays(), dto.createdBy()));
    }

    @GetMapping("/by-product/{sourceProductId}")
    public ResponseEntity<List<EventPointRuleResponse>> listByProduct(@PathVariable Long sourceProductId) {
        return ResponseEntity.ok(this.eventPointRuleQuery.getEventPointRulesBySourceProductId(sourceProductId).stream()
                .map(dto -> new EventPointRuleResponse(dto.ruleId(), dto.sourceProductId(), dto.eventSizeId(),
                        dto.eventTypeId(), dto.earnPoints(), dto.burnPoints(), dto.ruleActive(),
                        dto.pointsExpirationDays(), dto.createdBy())).toList());
    }

    @PostMapping
    public ResponseEntity<EventPointRuleResponse> create(@Valid @RequestBody CreateEventPointRuleRequest request) {
        var dto = this.eventPointRuleCommand.createEventPointRule(new CreateEventPointRuleCommandDto(
                request.sourceProductId(), request.eventTypeId(), request.eventSizeId(),
                request.earnPoints(), request.burnPoints(), request.ruleActive(),
                request.pointsExpirationDays(), request.createdBy()));
        return ResponseEntity.ok(new EventPointRuleResponse(dto.ruleId(), dto.sourceProductId(), dto.eventSizeId(),
                dto.eventTypeId(), dto.earnPoints(), dto.burnPoints(), dto.ruleActive(),
                dto.pointsExpirationDays(), dto.createdBy()));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<EventPointRuleResponse> patch(@PathVariable Long id,
                                                        @Valid @RequestBody UpdateEventPointRuleRequest request) {
        var dto = this.eventPointRuleCommand.updateEventPointRule(id, new UpdateEventPointRuleCommandDto(
                request.earnPoints(), request.burnPoints(), request.ruleActive(), request.pointsExpirationDays()));
        return ResponseEntity.ok(new EventPointRuleResponse(dto.ruleId(), dto.sourceProductId(), dto.eventSizeId(),
                dto.eventTypeId(), dto.earnPoints(), dto.burnPoints(), dto.ruleActive(),
                dto.pointsExpirationDays(), dto.createdBy()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        this.eventPointRuleCommand.deleteEventPointRule(id);
        return ResponseEntity.noContent().build();
    }
}
