package recipe.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import recipe.entity.Recipe;

public interface RecipeRecipeDao extends JpaRepository<Recipe, Long> {
}
