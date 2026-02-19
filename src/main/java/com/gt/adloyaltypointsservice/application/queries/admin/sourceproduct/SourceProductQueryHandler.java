package com.gt.adloyaltypointsservice.application.queries.admin.sourceproduct;

import com.gt.adloyaltypointsservice.application.dto.SourceProductDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.persistence.repositories.SourceProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SourceProductQueryHandler implements SourceProductQuery {

    private final SourceProductRepository sourceProductRepository;

    public SourceProductQueryHandler(SourceProductRepository sourceProductRepository) {
        this.sourceProductRepository = sourceProductRepository;
    }

    @Override
    public List<SourceProductDto> getAllSourceProducts() {
        return this.sourceProductRepository.findAll().stream()
                .map(SourceProductDto::mapFromEntity).toList();
    }

    @Override
    public SourceProductDto getSourceProductById(long id) {
        return SourceProductDto.mapFromEntity(
                this.sourceProductRepository.findById(id)
                        .orElseThrow(() -> new ResourceNotFoundError("SourceProduct", id)));
    }
}
