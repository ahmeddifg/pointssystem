package com.gt.adloyaltypointsservice.channels.web.controllers.admin;

import com.gt.adloyaltypointsservice.application.commands.admin.loyaltyuser.LoyaltyUserCommand;
import com.gt.adloyaltypointsservice.application.queries.admin.loyaltyuser.LoyaltyUserQuery;
import com.gt.adloyaltypointsservice.channels.web.request.CreateLoyaltyUserRequest;
import com.gt.adloyaltypointsservice.channels.web.response.LoyaltyUserResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/v1/users")
public class LoyaltyUserAdminController {

    private LoyaltyUserQuery loyaltyUserQuery;
    private LoyaltyUserCommand loyaltyUserCommand;


    public LoyaltyUserAdminController(LoyaltyUserQuery loyaltyUserQuery, LoyaltyUserCommand loyaltyUserCommand) {
    this.loyaltyUserCommand=loyaltyUserCommand;
    this.loyaltyUserQuery=loyaltyUserQuery;
    }

    @GetMapping
    public ResponseEntity<List<LoyaltyUserResponse>> list() {
        return ResponseEntity.ok(this.loyaltyUserQuery.getAllLoyaltyUsers().stream()
                .map(LoyaltyUserResponse::fromModel).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoyaltyUserResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(LoyaltyUserResponse.fromModel(this.loyaltyUserQuery.getLoyaltyUserById(id)));
    }

    @PostMapping
    public ResponseEntity<LoyaltyUserResponse> create(@Valid @RequestBody CreateLoyaltyUserRequest request) {
        return ResponseEntity.ok(LoyaltyUserResponse.fromModel(this.loyaltyUserCommand.createLoyaltyUser(request)));
    }
}
