package com.gt.adloyaltypointsservice.channels.web.controllers.admin;

import com.gt.adloyaltypointsservice.application.commands.admin.sourceproduct.SourceProductCommand;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateSourceProductCommandDto;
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
                .map(dto -> new SourceProductResponse(dto.sourceProductId(), dto.productName())).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SourceProductResponse> getById(@PathVariable Long id) {
        var dto = this.sourceProductQuery.getSourceProductById(id);
        return ResponseEntity.ok(new SourceProductResponse(dto.sourceProductId(), dto.productName()));
    }

    @PostMapping
    public ResponseEntity<SourceProductResponse> create(@Valid @RequestBody CreateSourceProductRequest request) {
        var dto = this.sourceProductCommand.createSourceProduct(new CreateSourceProductCommandDto(request.sourceProductId(), request.productName()));
        return ResponseEntity.ok(new SourceProductResponse(dto.sourceProductId(), dto.productName()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SourceProductResponse> update(@PathVariable Long id,
                                                        @Valid @RequestBody CreateSourceProductRequest request) {
        var dto = this.sourceProductCommand.updateSourceProduct(id, new CreateSourceProductCommandDto(request.sourceProductId(), request.productName()));
        return ResponseEntity.ok(new SourceProductResponse(dto.sourceProductId(), dto.productName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        this.sourceProductCommand.deleteSourceProduct(id);
        return ResponseEntity.noContent().build();
    }
}
