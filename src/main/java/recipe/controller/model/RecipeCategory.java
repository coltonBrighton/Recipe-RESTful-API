package recipe.controller.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import recipe.entity.Category;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
public class RecipeCategory {
    private Long categoryId;
    private String categoryName;

    private Set<RecipeRecipeData> recipes = new HashSet<>();

    public RecipeCategory(Category category) {
        categoryId = category.getCategoryId();
        categoryName = category.getCategoryName();

        if (category.getRecipes() != null) {
            this.recipes = category.getRecipes().stream()
                    .map(RecipeRecipeData::new)
                    .collect(Collectors.toSet());
        }
    }
}
