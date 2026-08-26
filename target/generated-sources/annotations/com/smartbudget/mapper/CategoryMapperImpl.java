package com.smartbudget.mapper;

import com.smartbudget.dto.CategoryDtos;
import com.smartbudget.entity.Category;
import com.smartbudget.enums.CategoryType;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-25T17:35:04-0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 23 (Oracle Corporation)"
)
@Component
public class CategoryMapperImpl implements CategoryMapper {

    @Override
    public CategoryDtos.CategoryResponse toResponse(Category entity) {
        if ( entity == null ) {
            return null;
        }

        UUID id = null;
        String name = null;
        CategoryType type = null;
        boolean active = false;

        id = entity.getId();
        name = entity.getName();
        type = entity.getType();
        active = entity.isActive();

        CategoryDtos.CategoryResponse categoryResponse = new CategoryDtos.CategoryResponse( id, name, type, active );

        return categoryResponse;
    }
}
