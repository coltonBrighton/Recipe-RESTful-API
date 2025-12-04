package recipe.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import recipe.entity.Category;

public interface RecipeCategoryDao extends JpaRepository<Category, Long> {
}
