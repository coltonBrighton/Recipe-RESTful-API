package recipe.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import recipe.entity.Ingredient;

public interface RecipeIngredientDao extends JpaRepository<Ingredient, Long> {
}
