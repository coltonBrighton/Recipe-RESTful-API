package recipe.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import recipe.controller.model.RecipeCategory;
import recipe.controller.model.RecipeIngredient;
import recipe.controller.model.RecipeRecipeData;
import recipe.service.RecipeService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recipes")
@Slf4j
public class RecipeController {
    //inject RecipeService
    @Autowired
    RecipeService recipeService;

    // Create, Read, Update, Delete Recipes

    // READ Recipes
    @GetMapping("/")
    public List<RecipeRecipeData> listRecipes() {
        return recipeService.retrieveAllRecipes();
    }

    // Get Recipe by ID
    @GetMapping("{recipeId}")
    public RecipeRecipeData getRecipeById(@PathVariable Long recipeId) {
        return recipeService.retrieveRecipeById(recipeId);
    }

    // CREATE
    @PostMapping("/")
    @ResponseStatus(code = HttpStatus.CREATED)
    public RecipeRecipeData createRecipe(
            @RequestBody RecipeRecipeData recipeRecipeData
    ) {
        log.info("Creating Recipe: {}", recipeRecipeData);
        return recipeService.saveRecipe(recipeRecipeData);
    }

    // UPDATE
    @PutMapping("{recipeId}")
    public RecipeRecipeData updateRecipe(
            @PathVariable Long recipeId,
            @RequestBody RecipeRecipeData recipeRecipeData
    ) {
      log.info("Updating Recipe: {}", recipeRecipeData);
      recipeRecipeData.setRecipeId(recipeId);
      return recipeService.saveRecipe(recipeRecipeData);
    }

    // DELETE
    @DeleteMapping("{recipeId}")
    public Map<String, String> deleteRecipeById(@PathVariable Long recipeId){
        recipeService.deleteRecipeById(recipeId);
        return Map.of("message", "Recipe deleted successfully",
                "recipeId", recipeId.toString());
    }

    // Create, Read, Update, Delete Categories

    // READ
    @GetMapping("/categories")
    public List<RecipeCategory> listCategories() {
        return recipeService.retrieveAllCategories();
    }

    @GetMapping("/categories/{categoryId}")
    public RecipeCategory getCategoryById(@PathVariable Long categoryId) {
        return recipeService.retrieveCategoryById(categoryId);
    }

    // CREATE
    @PostMapping("/categories")
    @ResponseStatus(code = HttpStatus.CREATED)
    public RecipeCategory createCategory(
            @RequestBody RecipeCategory recipeCategory
    ) {
        log.info("Creating Category: {}", recipeCategory);
        return recipeService.saveCategory(recipeCategory);
    }

    // UPDATE
    @PutMapping("/categories/{categoryId}")
    public RecipeCategory updateCategory(
            @PathVariable Long categoryId,
            @RequestBody RecipeCategory recipeCategory
    ) {
        log.info("Updating Category: {}", recipeCategory);
        recipeCategory.setCategoryId(categoryId);
        return recipeService.saveCategory(recipeCategory);
    }

    // DELETE
    @DeleteMapping("/categories/{categoryId}")
    public Map<String, String> deleteCategoryById(@PathVariable Long categoryId) {
        recipeService.deleteCategoryById(categoryId);
        return Map.of("message", "Category deleted successfully",
                "recipeId", categoryId.toString());
    }

    // Create, Read, Update, Delete Ingredients

    // READ
    @GetMapping("/ingredients")
    public List<RecipeIngredient> listIngredients() {
        return recipeService.retrieveAllIngredients();
    }

    @GetMapping("/ingredients/{ingredientId}")
    public RecipeIngredient getIngredientById(@PathVariable Long ingredientId) {
        return recipeService.retrieveIngredientById(ingredientId);
    }

    // CREATE
    @PostMapping("/ingredients")
    @ResponseStatus(code = HttpStatus.CREATED)
    public RecipeIngredient createIngredient(
            @RequestBody RecipeIngredient recipeIngredient
    ) {
        log.info("Creating Ingredient: {}", recipeIngredient);
        return recipeService.saveIngredient(recipeIngredient);
    }

    // UPDATE
    @PutMapping("/ingredients/{ingredientId}")
    public RecipeIngredient updateIngredient(
            @PathVariable Long ingredientId,
            @RequestBody RecipeIngredient recipeIngredient
    ) {
        log.info("Updating Ingredient: {}", recipeIngredient);
        recipeIngredient.setIngredientId(ingredientId);
        return recipeService.saveIngredient(recipeIngredient);
    }

    // DELETE
    @DeleteMapping("/ingredients/{ingredientId}")
    public Map<String, String> deleteIngredientById(@PathVariable Long ingredientId) {
        recipeService.deleteIngredientById(ingredientId);
        return Map.of("message", "Ingredient deleted successfully",
                "recipeId", ingredientId.toString());
    }

    @PutMapping("/{recipeId}/ingredient/{ingredientId}")
    public Map<String, String> joinRecipesAndIngredients(@PathVariable Long recipeId,
                                                  @PathVariable Long ingredientId) {
        log.info("Assigning recipe with ID {} and ingredient with ID {}",
                recipeId, ingredientId);
        recipeService.joinRecipesAndIngredients(recipeId, ingredientId);
        return Map.of("message", "Recipe with ID={" + recipeId + "}"
                + " has been assigned to ingredient with ID={" + ingredientId + "}");
    }

    @DeleteMapping("/{recipeId}/ingredients/{ingredientId}")
    public Map<String, String> removeRecipeFromIngredient(@PathVariable Long recipeId,
                                                           @PathVariable Long ingredientId) {
        log.info("Removing recipe with ID {} from ingredient with ID {}", recipeId,
                ingredientId);
        recipeService.removeRecipeFromIngredient(recipeId, ingredientId);
        return Map.of("message", "recipe with ID=" + recipeId
                + " has been unassigned from ingredient with ID=" + ingredientId);
    }

}
