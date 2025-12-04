package recipe.controller.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import recipe.entity.Ingredient;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
public class RecipeIngredient {
    private Long ingredientId;
    private String ingredientName;

    private Set<RecipeRecipeData> recipes = new HashSet<>();

    public RecipeIngredient(Ingredient ingredient) {
        ingredientId = ingredient.getIngredientId();
        ingredientName = ingredient.getIngredientName();
    }
}
