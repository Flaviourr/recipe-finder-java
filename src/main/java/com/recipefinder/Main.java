package com.recipefinder;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("           ?? RECIPE FINDER SYSTEM");
        System.out.println("==================================================");
        
        RecipeFinder finder = new RecipeFinder();
        Scanner scanner = new Scanner(System.in);
        
        // Display welcome message
        displayWelcome(finder);
        
        boolean running = true;
        while (running) {
            displayMenu();
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    searchRecipes(finder, scanner);
                    break;
                case "2":
                    viewAllRecipes(finder);
                    break;
                case "3":
                    viewStatistics(finder);
                    break;
                case "4":
                    interactiveDemo(finder, scanner);
                    break;
                case "5":
                    running = false;
                    System.out.println("\nThank you for using Recipe Finder!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-5.");
            }
        }
        
        scanner.close();
    }
    
    private static void displayWelcome(RecipeFinder finder) {
        Map<String, Integer> stats = finder.getStatistics();
        System.out.println("\n?? SYSTEM STATUS:");
        System.out.println("   ? Recipes in database: " + stats.get("totalRecipes"));
        System.out.println("   ? Total ingredients tracked: " + stats.get("totalIngredients"));
        System.out.println("   ? System: ? OPERATIONAL");
        System.out.println();
    }
    
    private static void displayMenu() {
        System.out.println("\n?? MAIN MENU:");
        System.out.println("   1. ?? Search for recipes");
        System.out.println("   2. ?? View all recipes");
        System.out.println("   3. ?? View statistics");
        System.out.println("   4. ?? Interactive demo");
        System.out.println("   5. ? Exit");
        System.out.print("\nEnter your choice (1-5): ");
    }
    
    private static void searchRecipes(RecipeFinder finder, Scanner scanner) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("?? RECIPE SEARCH");
        System.out.println("=".repeat(50));
        
        System.out.print("\nEnter ingredients you have (comma separated): ");
        String input = scanner.nextLine().trim().toLowerCase();
        
        if (input.isEmpty()) {
            System.out.println("? No ingredients entered!");
            return;
        }
        
        // Parse ingredients
        List<String> ingredients = Arrays.asList(input.split(","));
        ingredients = ingredients.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .toList();
        
        System.out.println("\n?? Your ingredients: " + String.join(", ", ingredients));
        System.out.println("\n?? Searching...\n");
        
        // Find perfect matches
        List<Recipe> perfectMatches = finder.findRecipes(ingredients);
        
        System.out.println("? PERFECT MATCHES (" + perfectMatches.size() + "):");
        if (perfectMatches.isEmpty()) {
            System.out.println("   No perfect matches found.");
        } else {
            for (Recipe recipe : perfectMatches) {
                System.out.println("   ? " + recipe.getName() + " (" + recipe.getPrepTime() + " min)");
            }
        }
        
        // Find partial matches
        Map<Recipe, Integer> partialMatches = finder.findPartialMatches(ingredients);
        
        System.out.println("\n??  PARTIAL MATCHES (" + partialMatches.size() + "):");
        if (partialMatches.isEmpty()) {
            System.out.println("   No partial matches found.");
        } else {
            for (Map.Entry<Recipe, Integer> entry : partialMatches.entrySet()) {
                Recipe recipe = entry.getKey();
                int matchCount = entry.getValue();
                int totalIngredients = recipe.getIngredients().size();
                int percentage = (matchCount * 100) / totalIngredients;
                
                System.out.printf("   ? %s - %d%% match (have %d/%d ingredients)%n",
                    recipe.getName(), percentage, matchCount, totalIngredients);
                
                List<String> missing = recipe.getMissingIngredients(ingredients);
                System.out.println("     Missing: " + String.join(", ", missing));
            }
        }
        
        // Show detailed view if there are matches
        if (!perfectMatches.isEmpty()) {
            System.out.print("\nView recipe details? (y/n): ");
            if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                for (Recipe recipe : perfectMatches) {
                    System.out.println("\n" + "-".repeat(40));
                    System.out.println("???  " + recipe.getName());
                    System.out.println("-".repeat(40));
                    System.out.println("? Time: " + recipe.getPrepTime() + " minutes");
                    System.out.println("?? Ingredients: " + String.join(", ", recipe.getIngredients()));
                    System.out.println("\n????? Instructions:");
                    System.out.println(recipe.getInstructions());
                }
            }
        }
    }
    
    private static void viewAllRecipes(RecipeFinder finder) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("?? ALL RECIPES IN DATABASE");
        System.out.println("=".repeat(50));
        
        List<Recipe> allRecipes = finder.getAllRecipes();
        
        for (int i = 0; i < allRecipes.size(); i++) {
            Recipe recipe = allRecipes.get(i);
            System.out.printf("\n%d. %s%n", i + 1, recipe.toString());
        }
    }
    
    private static void viewStatistics(RecipeFinder finder) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("?? SYSTEM STATISTICS");
        System.out.println("=".repeat(50));
        
        Map<String, Integer> stats = finder.getStatistics();
        List<Recipe> allRecipes = finder.getAllRecipes();
        
        System.out.println("\n?? GENERAL STATS:");
        System.out.println("   ? Total recipes: " + stats.get("totalRecipes"));
        System.out.println("   ? Total ingredients tracked: " + stats.get("totalIngredients"));
        
        // Find most common ingredients
        Map<String, Integer> ingredientFrequency = new HashMap<>();
        for (Recipe recipe : allRecipes) {
            for (String ingredient : recipe.getIngredients()) {
                ingredientFrequency.put(ingredient, 
                    ingredientFrequency.getOrDefault(ingredient, 0) + 1);
            }
        }
        
        // Sort by frequency
        List<Map.Entry<String, Integer>> sortedIngredients = new ArrayList<>(
            ingredientFrequency.entrySet());
        sortedIngredients.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        
        System.out.println("\n?? MOST COMMON INGREDIENTS:");
        for (int i = 0; i < Math.min(5, sortedIngredients.size()); i++) {
            Map.Entry<String, Integer> entry = sortedIngredients.get(i);
            System.out.printf("   %d. %s (in %d recipes)%n", 
                i + 1, entry.getKey(), entry.getValue());
        }
        
        // Quick tips
        System.out.println("\n?? QUICK TIPS:");
        System.out.println("   ? Having eggs, onion, and tomato gives you 3+ recipe options");
        System.out.println("   ? Pasta + tomato = quick meal");
        System.out.println("   ? Bread + cheese = grilled cheese sandwich");
    }
    
    private static void interactiveDemo(RecipeFinder finder, Scanner scanner) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("?? INTERACTIVE DEMO");
        System.out.println("=".repeat(50));
        
        System.out.println("\nTry these ingredient combinations:");
        System.out.println("1. eggs, onion, tomato");
        System.out.println("2. pasta, tomato, garlic");
        System.out.println("3. bread, cheese, butter");
        System.out.println("4. lettuce, tomato, cucumber");
        
        System.out.print("\nEnter combination number (1-4) or your own ingredients: ");
        String input = scanner.nextLine().trim();
        
        List<String> ingredients;
        switch (input) {
            case "1":
                ingredients = Arrays.asList("eggs", "onion", "tomato");
                break;
            case "2":
                ingredients = Arrays.asList("pasta", "tomato", "garlic");
                break;
            case "3":
                ingredients = Arrays.asList("bread", "cheese", "butter");
                break;
            case "4":
                ingredients = Arrays.asList("lettuce", "tomato", "cucumber");
                break;
            default:
                // Use as custom input
                ingredients = Arrays.asList(input.split(","));
                ingredients = ingredients.stream()
                        .map(String::trim)
                        .filter(s -> !s.isEmpty())
                        .toList();
        }
        
        System.out.println("\n?? Testing with: " + String.join(", ", ingredients));
        
        List<Recipe> matches = finder.findRecipes(ingredients);
        System.out.println("\n? You can make " + matches.size() + " recipe(s):");
        
        for (Recipe recipe : matches) {
            System.out.println("\n? " + recipe.getName() + " ?");
            System.out.println("   Time: " + recipe.getPrepTime() + " minutes");
            System.out.println("   Ingredients: " + String.join(", ", recipe.getIngredients()));
        }
        
        if (matches.isEmpty()) {
            System.out.println("\n?? Tip: Try adding more common ingredients like eggs, onion, or tomato!");
        }
    }
}
