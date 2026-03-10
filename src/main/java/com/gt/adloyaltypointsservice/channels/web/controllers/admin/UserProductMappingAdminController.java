package com.gt.adloyaltypointsservice.channels.web.controllers.admin;

import com.gt.adloyaltypointsservice.application.commands.admin.userproductmapping.UserProductMappingCommand;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateUserProductMappingCommandDto;
import com.gt.adloyaltypointsservice.application.queries.admin.userproductmapping.UserProductMappingQuery;
import com.gt.adloyaltypointsservice.channels.web.request.CreateUserProductMappingRequest;
import com.gt.adloyaltypointsservice.channels.web.response.UserProductMappingResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/v1/user-product-mappings")
public class UserProductMappingAdminController {

    private final UserProductMappingQuery userProductMappingQuery;
    private final UserProductMappingCommand userProductMappingCommand;

    public UserProductMappingAdminController(UserProductMappingQuery userProductMappingQuery,
                                             UserProductMappingCommand userProductMappingCommand) {
        this.userProductMappingQuery = userProductMappingQuery;
        this.userProductMappingCommand = userProductMappingCommand;
    }

    @GetMapping("/user/{internalUserId}")
    public ResponseEntity<List<UserProductMappingResponse>> listByUser(@PathVariable Long internalUserId) {
        // build test case for this API
        return ResponseEntity.ok(this.userProductMappingQuery.getUserProductMappingsByUser(internalUserId).stream()
                .map(dto -> new UserProductMappingResponse(dto.internalUserId(), dto.sourceProductId(), dto.userProductExternalId())).toList());
    }

    @PostMapping
    public ResponseEntity<UserProductMappingResponse> create(
            @Valid @RequestBody CreateUserProductMappingRequest request) {
        var dto = this.userProductMappingCommand.createUserProductMapping(new CreateUserProductMappingCommandDto(
                request.internalUserId(), request.sourceProductId(), request.userProductExternalId()));
        return ResponseEntity.ok(new UserProductMappingResponse(dto.internalUserId(), dto.sourceProductId(), dto.userProductExternalId()));
    }

    @DeleteMapping("/{internalUserId}/{sourceProductId}")
    public ResponseEntity<Void> delete(@PathVariable Long internalUserId,
                                       @PathVariable Long sourceProductId) {
        this.userProductMappingCommand.deleteUserProductMapping(internalUserId, sourceProductId);
        return ResponseEntity.noContent().build();
    }
}
