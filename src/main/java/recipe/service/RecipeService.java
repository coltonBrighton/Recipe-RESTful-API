package recipe.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import recipe.controller.model.RecipeCategory;
import recipe.controller.model.RecipeIngredient;
import recipe.controller.model.RecipeRecipeData;
import recipe.dao.RecipeCategoryDao;
import recipe.dao.RecipeIngredientDao;
import recipe.dao.RecipeRecipeDao;
import recipe.entity.Category;
import recipe.entity.Ingredient;
import recipe.entity.Recipe;

import java.util.*;

@Service
public class RecipeService {
    // inject RecipeRecipeDao
    @Autowired
    RecipeRecipeDao recipeRecipeDao;
    // inject RecipeIngredientDao
    @Autowired
    RecipeIngredientDao recipeIngredientDao;
    //inject RecipeCategoryDao
    @Autowired
    RecipeCategoryDao recipeCategoryDao;

    // Create, Read, Update, Delete Recipes

    //Save Recipe Data
    @Transactional(readOnly = false)
    public RecipeRecipeData saveRecipe(RecipeRecipeData rrd) {
        Recipe r = findOrCreateRecipe(rrd.getRecipeId());

        setRecipeFields(r, rrd);
        return new RecipeRecipeData(recipeRecipeDao.save(r));
    }

    private Recipe findOrCreateRecipe(Long recipeId) {
        if (Objects.isNull(recipeId)) {
            return new Recipe();
        } else {
            return findRecipeById(recipeId);
        }
    }

    //throw NSEE if recipe does not exist
    private Recipe findRecipeById(Long recipeId) {
        return recipeRecipeDao.findById(recipeId)
                .orElseThrow(() -> new NoSuchElementException(
                        "Recipe with ID={" + recipeId + "} does not exist."
                ));
    }

    private void setRecipeFields(Recipe r, RecipeRecipeData rrd) {
        r.setName(rrd.getRecipeName());
        r.setDescription(rrd.getDescription());
        r.setPrepTime(rrd.getPrepTime());
        r.setCookTime(rrd.getCookTime());
        r.setServings(rrd.getServings());
    }

    @Transactional(readOnly = true)
    public List<RecipeRecipeData> retrieveAllRecipes() {
        // @formatter:off
        return recipeRecipeDao.findAll().stream()
                .map(RecipeRecipeData::new).toList();
        // @formatter:on
    }

    @Transactional(readOnly = true)
    public RecipeRecipeData retrieveRecipeById(Long recipeId) {
        Recipe r = findRecipeById(recipeId);
        RecipeRecipeData rrd = new RecipeRecipeData(r);

        // Get all ingredients in the recipe
        Set<RecipeIngredient> ingredients = new HashSet<>();

        for (Ingredient i : r.getIngredients()) {
            ingredients.add(new RecipeIngredient(i));
        }

        rrd.setIngredients(ingredients);
        return rrd;
    }

    @Transactional(readOnly = false)
    public void deleteRecipeById(Long recipeId) {
        Recipe r = findRecipeById(recipeId);

        // Remove Recipe From its ingredients
        r.getIngredients()
                .forEach((ingredient) -> ingredient.getRecipes().remove(r));
        // Clear all ingredients assigned to recipe
        r.getIngredients().clear();

        // save changes
        recipeRecipeDao.save(r);
        recipeRecipeDao.delete(r);
    }
    // Create, Read, Update, Delete Ingredients

    @Transactional(readOnly = false)
    public RecipeIngredient saveIngredient(RecipeIngredient ri) {
        Ingredient i = findOrCreateIngredient(ri.getIngredientId());

        setIngredientFields(i, ri);

        return new RecipeIngredient(recipeIngredientDao.save(i));
    }

    private Ingredient findOrCreateIngredient(Long ingredientId) {
        if(Objects.isNull(ingredientId)) {
            return new Ingredient();
        } else {
            return findIngredientById(ingredientId);
        }
    }

    private Ingredient findIngredientById(long ingredientId) {
        return recipeIngredientDao.findById(ingredientId)
                .orElseThrow(() -> new NoSuchElementException(
                        "Ingredient with ID={" + ingredientId + "} does not exist."
                ));
    }

    private void setIngredientFields(Ingredient i, RecipeIngredient ri) {
        i.setIngredientName(ri.getIngredientName());
    }

    @Transactional(readOnly = true)
    public List<RecipeIngredient> retrieveAllIngredients() {
        // @formatter:off
        return recipeIngredientDao.findAll().stream()
                .map(RecipeIngredient::new).toList();
        // @formatter:on
    }

    @Transactional(readOnly = true)
    public RecipeIngredient retrieveIngredientById(Long ingredientId) {
        Ingredient i = findIngredientById(ingredientId);
        RecipeIngredient ri = new RecipeIngredient(i);

        Set<RecipeRecipeData> recipes = new HashSet<>();
        for (Recipe r : i.getRecipes()) {
            recipes.add(new RecipeRecipeData(r));
        }
        ri.setRecipes(recipes);
        return ri;
    }

    @Transactional(readOnly = false)
    public void deleteIngredientById(Long ingredientId) {
        Ingredient i = findIngredientById(ingredientId);

        // Remove ingredient from assigned Recipes
        i.getRecipes()
                .forEach((recipe) -> recipe.getIngredients().remove(ingredientId));
        // clear all recipes assigned to the ingredients
        i.getRecipes().clear();
        // save changes
        recipeIngredientDao.save(i);
        recipeIngredientDao.delete(i);
    }


    // Create, Read, Update, Delete, Categories

    @Transactional(readOnly = false)
    public RecipeCategory saveCategory(RecipeCategory rc) {
        Category c = findOrCreateCategory(rc.getCategoryId());

        setCategoryFields(c, rc);
        return new RecipeCategory(recipeCategoryDao.save(c));
    }

    private Category findOrCreateCategory(Long categoryId) {
        if(Objects.isNull(categoryId)) {
            return new Category();
        } else {
            return findCategoryById(categoryId);
        }
    }

    private Category findCategoryById(Long categoryId) {
        return recipeCategoryDao.findById(categoryId)
                .orElseThrow(() -> new NoSuchElementException(
                        "Category with ID={" + categoryId + "} does not exist."
                ));
    }

    private void setCategoryFields(Category c, RecipeCategory rc) {
        c.setCategoryName(rc.getCategoryName());
    }

    @Transactional(readOnly = true)
    public List<RecipeCategory> retrieveAllCategories() {
        // @formatter:off
        return recipeCategoryDao.findAll().stream()
                .map(RecipeCategory::new).toList();
        // @formatter:on
    }

    @Transactional(readOnly = true)
    public RecipeCategory retrieveCategoryById(Long categoryId) {
        Category c = findCategoryById(categoryId);
        RecipeCategory rc = new RecipeCategory(c);
        return rc;
    }

    @Transactional(readOnly = false)
    public void deleteCategoryById(Long categoryId) {
        Category c = findCategoryById(categoryId);
        recipeCategoryDao.delete(c);
    }

    // Assign and Unassign Recipes and ingredients
    @Transactional(readOnly = false)
    public void joinRecipesAndIngredients(Long recipeId, Long ingredientId) {
        Recipe r = findRecipeById(recipeId);
        Ingredient i = findIngredientById(ingredientId);

        r.getIngredients().add(i);
        i.getRecipes().add(r);
    }

    public void removeRecipeFromIngredient(Long recipeId, Long ingredientId) {
        Recipe r = findRecipeById(recipeId);
        Ingredient i = findIngredientById(ingredientId);

        r.getIngredients().remove(i);
        i.getRecipes().remove(r);

        recipeRecipeDao.save(r);
        recipeIngredientDao.save(i);
    }

}
