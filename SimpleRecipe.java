public class SimpleRecipe {
    public static void main(String[] args) {
        System.out.println("?? SIMPLE RECIPE FINDER");
        System.out.println("========================");
        
        String[] recipes = {"Pasta", "Omelette", "Salad"};
        String[] ingredients = {"eggs", "onion", "tomato"};
        
        System.out.println("Your ingredients: " + String.join(", ", ingredients));
        System.out.println("Recipes available: " + String.join(", ", recipes));
        System.out.println("? Java is working!");
    }
}
