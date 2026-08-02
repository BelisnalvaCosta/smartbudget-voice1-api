package com.smartbudget.repository;
import com.smartbudget.entity.Budget;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface BudgetRepository extends JpaRepository<Budget,UUID>{
    List<Budget> findByUserIdOrderByMonthDesc(UUID userId);
}
