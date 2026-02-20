package com.gt.adloyaltypointsservice.channels.web.controllers.admin;

import com.gt.adloyaltypointsservice.application.commands.admin.sourceproduct.SourceProductCommand;
import com.gt.adloyaltypointsservice.application.queries.admin.sourceproduct.SourceProductQuery;
import com.gt.adloyaltypointsservice.channels.web.request.CreateSourceProductRequest;
import com.gt.adloyaltypointsservice.channels.web.response.SourceProductResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/v1/source-products")
public class SourceProductController {
    private SourceProductQuery sourceProductQuery;
    private SourceProductCommand sourceProductCommand;

    public SourceProductController(SourceProductQuery sourceProductQuery, SourceProductCommand sourceProductCommand) {
        this.sourceProductCommand = sourceProductCommand;
        this.sourceProductQuery = sourceProductQuery;
    }

    @GetMapping
    public ResponseEntity<List<SourceProductResponse>> list() {
        return ResponseEntity.ok(this.sourceProductQuery.getAllSourceProducts().stream()
                .map(SourceProductResponse::fromModel).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SourceProductResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(SourceProductResponse.fromModel(this.sourceProductQuery.getSourceProductById(id)));
    }

    @PostMapping
    public ResponseEntity<SourceProductResponse> create(@Valid @RequestBody CreateSourceProductRequest request) {
        return ResponseEntity.ok(SourceProductResponse.fromModel(this.sourceProductCommand.createSourceProduct(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SourceProductResponse> update(@PathVariable Long id,
                                                        @Valid @RequestBody CreateSourceProductRequest request) {
        return ResponseEntity.ok(SourceProductResponse.fromModel(this.sourceProductCommand.updateSourceProduct(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        this.sourceProductCommand.deleteSourceProduct(id);
        return ResponseEntity.noContent().build();
    }
}
