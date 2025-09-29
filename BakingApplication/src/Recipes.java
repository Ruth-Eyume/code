public abstract class Recipes implements iRecipes {
    String ingredients;
    int timeToMake;
    int difficultyLevel;

    public Recipes(String ingredients, int timeToMake, int difficultyLevel){
        this.ingredients = ingredients;
        this.timeToMake = timeToMake;
        this.difficultyLevel = difficultyLevel;
    }

    public String getIngredients() {
        return ingredients;
    }

    public int getDifficultyLevel() {
        return difficultyLevel;
    }

    public int getTimeToMake() {
        return timeToMake;
    }
}
