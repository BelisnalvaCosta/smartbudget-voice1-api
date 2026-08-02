package com.smartbudget.mapper;

import com.smartbudget.dto.TransactionDtos;
import com.smartbudget.entity.Category;
import com.smartbudget.entity.Transaction;
import com.smartbudget.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-08-02T00:46:13-0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 23 (Oracle Corporation)"
)
@Component
public class TransactionMapperImpl implements TransactionMapper {

    @Override
    public TransactionDtos.TransactionResponse toResponse(Transaction entity) {
        if ( entity == null ) {
            return null;
        }

        UUID categoryId = null;
        String categoryName = null;
        UUID id = null;
        BigDecimal amount = null;
        String description = null;
        LocalDate transactionDate = null;
        TransactionType type = null;
        String source = null;

        categoryId = entityCategoryId( entity );
        categoryName = entityCategoryName( entity );
        id = entity.getId();
        amount = entity.getAmount();
        description = entity.getDescription();
        transactionDate = entity.getTransactionDate();
        type = entity.getType();
        source = entity.getSource();

        TransactionDtos.TransactionResponse transactionResponse = new TransactionDtos.TransactionResponse( id, amount, description, transactionDate, type, categoryId, categoryName, source );

        return transactionResponse;
    }

    private UUID entityCategoryId(Transaction transaction) {
        Category category = transaction.getCategory();
        if ( category == null ) {
            return null;
        }
        return category.getId();
    }

    private String entityCategoryName(Transaction transaction) {
        Category category = transaction.getCategory();
        if ( category == null ) {
            return null;
        }
        return category.getName();
    }
}
