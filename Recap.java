import java.util.Scanner;
 
public class Recap {
	public static void main(String[] args) {
    	Scanner input = new Scanner(System.in);
 
    	System.out.print("Enter your name: "); //user name
    	String name = input.nextLine();
 
    	System.out.print("Enter your age: "); //user age
    	int age = input.nextInt();
 
    	input.nextLine();
 
    	System.out.print("Enter your favourite programming language: "); //user language fav
    	String language = input.nextLine();
 
    	System.out.print("Enter your study hours per week: "); //user study hours
        double studyHours = input.nextDouble();
 
    	boolean isAdult = age >= 18;
 
    	greetStudent(name);
 
    	System.out.println("\n--- Student Profile ---");
    	System.out.println("Name: " + name);
    	System.out.println("Age: " + age);
    	System.out.println("Favourite Language: " + language);
    	System.out.println("Study Hours Per Week: " + studyHours);
    	System.out.println("Adult: " + isAdult);
        
        if (isAdult) {
            System.out.println("Note: You are an adult learner.");
        } else {
            System.out.println("Note: You are a young learner.");
        }

    	if (studyHours >= 25) {
        	System.out.println("Great study habit!");
    	} else {
        	System.out.println("Try to spend more time practising.");
    	}
 
    	for (int i = 1; i <= 3; i++) {
        	System.out.println("Keep learning Java!");
    	}
 
    	input.close();
	}
 
	public static void greetStudent(String name) {
    	System.out.println("Welcome, " + name + "!");
    }
}