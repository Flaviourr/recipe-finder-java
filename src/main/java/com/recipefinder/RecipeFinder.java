package com.recipefinder;

import java.util.*;

public class RecipeFinder {
    private List<Recipe> recipes;
    
    public RecipeFinder() {
        initializeRecipes();
    }
    
    private void initializeRecipes() {
        recipes = new ArrayList<>();
        
        // Add sample recipes to our database
        recipes.add(new Recipe(
            "Pasta with Tomato Sauce",
            Arrays.asList("pasta", "tomato", "garlic", "olive oil"),
            "1. Boil pasta in salted water\n2. Cook tomato sauce with garlic\n3. Mix and serve with basil",
            20
        ));
        
        recipes.add(new Recipe(
            "Vegetable Omelette",
            Arrays.asList("eggs", "onion", "bell pepper", "salt", "oil"),
            "1. Beat eggs\n2. Chop and saut? vegetables\n3. Pour eggs over vegetables\n4. Cook until set",
            15
        ));
        
        recipes.add(new Recipe(
            "Greek Salad",
            Arrays.asList("cucumber", "tomato", "onion", "feta cheese", "olive oil"),
            "1. Chop all vegetables\n2. Crumble feta cheese\n3. Mix with olive oil\n4. Serve chilled",
            10
        ));
        
        recipes.add(new Recipe(
            "Grilled Cheese Sandwich",
            Arrays.asList("bread", "cheese", "butter"),
            "1. Butter bread slices\n2. Add cheese between slices\n3. Grill until golden brown",
            10
        ));
        
        recipes.add(new Recipe(
            "Tomato Soup",
            Arrays.asList("tomato", "onion", "garlic", "cream", "salt"),
            "1. Cook tomatoes with onion and garlic\n2. Blend until smooth\n3. Add cream and season",
            25
        ));
    }
    
    // Find all recipes you can make
    public List<Recipe> findRecipes(List<String> availableIngredients) {
        List<Recipe> result = new ArrayList<>();
        for (Recipe recipe : recipes) {
            if (recipe.canMakeWith(availableIngredients)) {
                result.add(recipe);
            }
        }
        return result;
    }
    
    // Find recipes with partial matches
    public Map<Recipe, Integer> findPartialMatches(List<String> availableIngredients) {
        Map<Recipe, Integer> partialMatches = new HashMap<>();
        
        for (Recipe recipe : recipes) {
            int matchCount = 0;
            for (String ingredient : recipe.getIngredients()) {
                if (availableIngredients.contains(ingredient)) {
                    matchCount++;
                }
            }
            
            if (matchCount > 0 && matchCount < recipe.getIngredients().size()) {
                partialMatches.put(recipe, matchCount);
            }
        }
        
        return partialMatches;
    }
    
    // Get all recipes in database
    public List<Recipe> getAllRecipes() {
        return new ArrayList<>(recipes);
    }
    
    // Get recipe statistics
    public Map<String, Integer> getStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("totalRecipes", recipes.size());
        
        int totalIngredients = 0;
        for (Recipe recipe : recipes) {
            totalIngredients += recipe.getIngredients().size();
        }
        stats.put("totalIngredients", totalIngredients);
        
        return stats;
    }
}
