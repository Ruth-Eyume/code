public class ProcessRecipes extends Recipes{

    public ProcessRecipes(String ingredients, int timeToMake, int difficultyLevel) {
        super(ingredients, timeToMake, difficultyLevel);


    }
    public void printProcess(){
        System.out.println("********************************************");
        System.out.println("The ingredients are: " +getIngredients());
        System.out.println("The time to make: " +getTimeToMake());
        System.out.println("The difficulty level: " +getDifficultyLevel());
        System.out.println("********************************************");
    }

}
