package com.smartbudget.entity;
import com.smartbudget.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="transactions")
public class Transaction extends BaseEntity {
    @Column(nullable=false,precision=15,scale=2)
    private BigDecimal amount;

    @Column(nullable=false,length=255)
    private String description;

    @Column(nullable=false)
    private LocalDate transactionDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable=false,length=20)
    private TransactionType type;

    @ManyToOne(fetch=FetchType.LAZY,optional=false)
    @JoinColumn(name="user_id",nullable=false)
    private User user;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="category_id")
    private Category category;

    @Column(length=100)
    private String source;
}
