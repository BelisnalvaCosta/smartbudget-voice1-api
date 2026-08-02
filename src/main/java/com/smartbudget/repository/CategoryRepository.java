package com.smartbudget.repository;
import com.smartbudget.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface CategoryRepository extends JpaRepository<Category,UUID>{
    Optional<Category> findByNameIgnoreCase(String name);
}
