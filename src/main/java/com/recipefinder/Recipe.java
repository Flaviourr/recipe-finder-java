package com.recipefinder;

import java.util.List;
import java.util.ArrayList;

public class Recipe {
    private String name;
    private List<String> ingredients;
    private String instructions;
    private int prepTime; // in minutes
    
    public Recipe(String name, List<String> ingredients, String instructions, int prepTime) {
        this.name = name;
        this.ingredients = new ArrayList<>(ingredients);
        this.instructions = instructions;
        this.prepTime = prepTime;
    }
    
    // Getters
    public String getName() { return name; }
    public List<String> getIngredients() { return ingredients; }
    public String getInstructions() { return instructions; }
    public int getPrepTime() { return prepTime; }
    
    // Check if we can make this recipe with available ingredients
    public boolean canMakeWith(List<String> availableIngredients) {
        for (String ingredient : ingredients) {
            if (!availableIngredients.contains(ingredient)) {
                return false;
            }
        }
        return true;
    }
    
    // Get missing ingredients
    public List<String> getMissingIngredients(List<String> availableIngredients) {
        List<String> missing = new ArrayList<>();
        for (String ingredient : ingredients) {
            if (!availableIngredients.contains(ingredient)) {
                missing.add(ingredient);
            }
        }
        return missing;
    }
    
    @Override
    public String toString() {
        return String.format("%s (%d min): Needs %s", 
            name, prepTime, String.join(", ", ingredients));
    }
}
