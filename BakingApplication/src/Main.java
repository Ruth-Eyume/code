import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String ingredients;
        int timeToMake;
        int difficultyLevel;


        System.out.println("Enter the ingredients: ");
        ingredients = scanner.nextLine();
        System.out.println("Enter the time to make: ");
        timeToMake = scanner.nextInt();
        System.out.println("Enter the difficulty level: ");
        difficultyLevel = scanner.nextInt();



        ProcessRecipes processRecipes= new ProcessRecipes(ingredients, timeToMake, difficultyLevel);
        processRecipes.printProcess();

    }
}