package com.smartbudget.mapper;

import com.smartbudget.dto.BudgetDtos;
import com.smartbudget.entity.Budget;
import com.smartbudget.entity.Category;
import java.math.BigDecimal;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-09T19:22:13-0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 23 (Oracle Corporation)"
)
@Component
public class BudgetMapperImpl implements BudgetMapper {

    @Override
    public BudgetDtos.BudgetResponse toResponse(Budget entity) {
        if ( entity == null ) {
            return null;
        }

        UUID categoryId = null;
        String categoryName = null;
        UUID id = null;
        BigDecimal limitAmount = null;
        String month = null;
        String status = null;

        categoryId = entityCategoryId( entity );
        categoryName = entityCategoryName( entity );
        id = entity.getId();
        limitAmount = entity.getLimitAmount();
        month = entity.getMonth();
        if ( entity.getStatus() != null ) {
            status = entity.getStatus().name();
        }

        BudgetDtos.BudgetResponse budgetResponse = new BudgetDtos.BudgetResponse( id, limitAmount, month, status, categoryId, categoryName );

        return budgetResponse;
    }

    private UUID entityCategoryId(Budget budget) {
        Category category = budget.getCategory();
        if ( category == null ) {
            return null;
        }
        return category.getId();
    }

    private String entityCategoryName(Budget budget) {
        Category category = budget.getCategory();
        if ( category == null ) {
            return null;
        }
        return category.getName();
    }
}
