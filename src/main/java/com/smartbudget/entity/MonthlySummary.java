package com.smartbudget.entity;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity @Table(name="monthly_summaries",uniqueConstraints=@UniqueConstraint(columnNames={"user_id","month"}))
public class MonthlySummary extends BaseEntity {
    @Column(nullable=false,length=7)
    private String month;

    @Column(nullable=false,precision=15,scale=2)
    @Builder.Default
    private BigDecimal income=BigDecimal.ZERO;

    @Column(nullable=false,precision=15,scale=2)
    @Builder.Default
    private BigDecimal expense=BigDecimal.ZERO;

    @Column(nullable=false,precision=15,scale=2)
    @Builder.Default
    private BigDecimal savings=BigDecimal.ZERO;

    @ManyToOne(fetch=FetchType.LAZY,optional=false)
    @JoinColumn(name="user_id",nullable=false)
    private User user;
}
