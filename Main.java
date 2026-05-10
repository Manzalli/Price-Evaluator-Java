import java.util.Scanner; 
//no dia 4/5 (segunda-feira) eu aprendi isso no trabalho e relembrei em casa, o código está incompleto


class Product {
String name;
double price;
    void verificatorPrice() {

        if (price > 200) {
    System.out.println("This " +name+ " is expensive because it costs " +price+ " dollars");
        }else{
    System.out.println("The product is cheap!");
} 
    }
        } 

public class Main {
public static void main (String [] args) {

Scanner jdk = new Scanner (System.in);
String choice = "y";

Product p = new Product();

while (choice.equalsIgnoreCase ("y")){
System.out.println("\n ---- Price Evaluator ----");

System.out.println("Enter product name:");
p.name = jdk.nextLine();

System.out.println("Enter the product price:");

while (!jdk.hasNextDouble()) {
    System.out.println("Invalid input! Please enter a numeric value for the price");
    jdk.nextLine();
    }

p.price = jdk.nextDouble();
jdk.nextLine();
p.verificatorPrice();


System.out.println("Do you want to check another product ? (y for yes/n for no)");
choice = jdk.nextLine();
while (!choice.equalsIgnoreCase ("y" ) && !choice.equalsIgnoreCase("n")) {
    System.out.println("Invalid option! Please use y for yes or n for no");
    choice = jdk.nextLine();
    }
}

System.out.println("Closing the evaluator, Goodbye!");
jdk.close();

    }
}

//no dia 4/5 (segunda-feira) eu aprendi isso no trabalho e relembrei em casa, o código está incompleto