package recipe.controller.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import recipe.entity.Recipe;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
public class RecipeRecipeData {
    private Long recipeId;
    private String recipeName;
    private String description;
    private Integer prepTime;
    private Integer cookTime;
    private Integer servings;
    private String categoryName;

    private Set<RecipeIngredient> ingredients = new HashSet<>();

    public RecipeRecipeData(Recipe recipe) {
        recipeId = recipe.getRecipeId();
        recipeName = recipe.getName();
        description = recipe.getDescription();
        prepTime = recipe.getPrepTime();
        cookTime = recipe.getCookTime();
        servings = recipe.getServings();

        categoryName = recipe.getCategory()
                != null ? recipe.getCategory().getCategoryName() : null;

        ingredients = recipe.getIngredients() != null ?
                recipe.getIngredients().stream()
                        .map(RecipeIngredient::new)
                        .collect(Collectors.toSet()) : new HashSet<>();
    }
}
