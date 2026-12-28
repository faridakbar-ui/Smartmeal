
package com.example.smartmeal.repository;

import com.example.smartmeal.model.Meal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MealRepository extends JpaRepository<Meal, Long> {
}
