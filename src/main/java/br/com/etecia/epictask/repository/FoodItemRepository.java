package br.com.etecia.epictask.repository;

import br.com.etecia.epictask.model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
}
