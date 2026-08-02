package com.smartbudget.entity;
import com.smartbudget.enums.BudgetStatus;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="budgets")
public class Budget extends BaseEntity {
    @Column(nullable=false,precision=15,scale=2)
    private BigDecimal limitAmount;
    @Column(nullable=false,length=7)
    private String month;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false,length=20)
    @Builder.Default
    private BudgetStatus status=BudgetStatus.ACTIVE;
    @ManyToOne(fetch=FetchType.LAZY,optional=false)
    @JoinColumn(name="user_id",nullable=false)
    private User user;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="category_id")
    private Category category;
}