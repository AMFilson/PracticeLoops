import java.util.Scanner;

/**
 * @author andyf
 * @version 1.0
 * title:Practice Loops
 * date: Feb 3rd 2026
 * Demonstrates using while, do, and foor loop counting using
 * user-designated start, stop, and increment values
 *
 * References:
 * https://press.rebus.community/programmingfundamentals/chapter/java-examples-5/
 */

public class PracticeLoops {
  //creating a scanner object that can be used all throughout this class
  // but not taken out of this class to be used in another class
  private static Scanner universalInput = new Scanner(System.in);

  //building the main method/function which will call the other methods
  //this will be what always runs first
  public static void main(String[] args){

    //The objective here is to create variables
    //assign the variables to a corresponding function getValue()
    //Each call of getValue() will include a parameter inside the brackets
    //The parameter is defined in the function definition
    //Every time the function is called the value the user provides
    //will be assigned to the corresponding variable
    int start = getValue("Starting");
    int stop = getValue("Ending");
    int increment = getValue("Increment");

    //The values assigned to each variable control the settings of the loops
    //each loop will be a function defined within the class PracticeLoops
    //but outside of the main method
    whileLoop(start, stop, increment);
    doLoop(start, stop, increment);
    forLoop(start, stop, increment);

  }

  //Now we will define the getValue function
  //in brackets we define the data type, and give the parameter a descriptive name
  //we replace void with int because we want to return an int value
  public static int getValue(String name){

    System.out.printf("Enter %s value: ", name);
    //here we return the int variable expected from the user input
    return universalInput.nextInt();
    /* DEPRECATED CODE
    int value = input.nextInt();
    return value;
    */
  }
  //Now the task is to work on the 3 loops.
  //The loops are not expected to return anything thus we can use void as the data type
  //The parameters we still define according to what we did in lines 37-39 as follows:
  //(data-type start, data-type stop, data-type increment)
  //first the while loop
  public static void whileLoop(int start, int stop, int increment){
    System.out.printf("While loop counting from %d to %d by %d: \n", start, stop, increment);

    //define a new int variable count and assign it equal to start
    //count is the operational condition variable
    int count = start;
    //as long as the count is less than or equal to stop run this {block} of code
    while (count <= stop) {
      System.out.println(count);
      //take the current value of the count and add the increment value
      count = count + increment;
    }
  }

  //Now we are onto Do-While loop
  //This is an exact 1:1 rep of the whileLoop code, besides the placement of the operational condition
  //Ensures code runs at least once irrespective of initial status of operational condition variable
  public static void doLoop(int start, int stop, int increment){
    System.out.printf("Do-while loop counting from %d to %d by %d: \n", start, stop, increment);

    //define a new int variable count and assign it equal to start
    //count is the operational condition variable
    int count = start;
    //as long as the count is less than or equal to stop run this {block} of code
    do {
      System.out.println(count);
      //take the current value of the count and add the increment value
      count = count + increment;
      /*The operational condition is placed at the end of the loop*/
    } while(count <= stop);
  }

  //Now the for loop
  //again only thing that really changes is how the process is structured rather than the code itself
  //initialization is done within the for(initialization;condition;increment)
  //What is processed within the {} depends on your case
  //in this case it's the current value of the incremented variable
  public static void forLoop(int start, int stop, int increment){
    System.out.printf("For loop counting from %d to %d by %d: \n", start, stop, increment);

    for (int count = start; count <= stop; count += increment){
      System.out.println(count);
    }
  }

}
