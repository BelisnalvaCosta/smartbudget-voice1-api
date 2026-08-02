package com.smartbudget.repository;
import com.smartbudget.entity.Transaction;
import com.smartbudget.enums.TransactionType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
public interface TransactionRepository extends JpaRepository<Transaction,UUID>{
    List<Transaction> findByUserIdOrderByTransactionDateDescCreatedAtDesc(UUID userId);
    List<Transaction> findByUserIdAndTransactionDateBetweenOrderByTransactionDateDesc(UUID userId,LocalDate start,LocalDate end);
    @Query("select coalesce(sum(t.amount),0) from Transaction t where t.user.id=:u and t.type=:type and t.transactionDate between :s and :e")
    BigDecimal sumAmount(@Param("u") UUID userId,@Param("type") TransactionType type,@Param("s") LocalDate start,@Param("e") LocalDate end);
}
