package com.gt.adloyaltypointsservice.application.commands.admin.sourceproduct;

import com.gt.adloyaltypointsservice.application.dto.SourceProductDto;
import com.gt.adloyaltypointsservice.application.exceptions.ResourceNotFoundError;
import com.gt.adloyaltypointsservice.application.dto.commanddto.CreateSourceProductCommandDto;
import com.gt.adloyaltypointsservice.persistence.entities.SourceProductEntity;
import com.gt.adloyaltypointsservice.persistence.repositories.SourceProductRepository;
import org.springframework.stereotype.Service;

@Service
public class SourceProductCommandHandler implements SourceProductCommand {

    private final SourceProductRepository sourceProductRepository;

    public SourceProductCommandHandler(SourceProductRepository sourceProductRepository) {
        this.sourceProductRepository = sourceProductRepository;
    }

    @Override
    public SourceProductDto createSourceProduct(CreateSourceProductCommandDto createSourceProductRequest) {
        SourceProductEntity entity = new SourceProductEntity();
        entity.setSourceProductId(createSourceProductRequest.sourceProductId());
        entity.setProductName(createSourceProductRequest.productName());
        return SourceProductDto.mapFromEntity(this.sourceProductRepository.save(entity));
    }

    @Override
    public SourceProductDto updateSourceProduct(long id, CreateSourceProductCommandDto createSourceProductRequest) {
        SourceProductEntity entity = this.sourceProductRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundError("SourceProduct", id));
        entity.setSourceProductId(createSourceProductRequest.sourceProductId());
        entity.setProductName(createSourceProductRequest.productName());
        return SourceProductDto.mapFromEntity(this.sourceProductRepository.save(entity));
    }

    @Override
    public void deleteSourceProduct(long id) {
        if (!this.sourceProductRepository.existsById(id)) {
            throw new ResourceNotFoundError("SourceProduct", id);
        }
        this.sourceProductRepository.deleteById(id);
    }
}
