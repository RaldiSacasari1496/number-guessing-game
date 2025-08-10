import java.util.Scanner;

public class Main {
  public static void main (String[]args){

    int[] numbers = {10,20,30,40,50};
    Scanner device = new Scanner(System.in);
    System.out.println("Guess a number from the list: ");

    while(true){
      int guess = device.nextInt();
      boolean found = false;
      for(int num: numbers){
          if(guess == num) {
              found = true;
              break;
          }
      }
      if(found){
        System.out.println("You guessed right!");
        break;
       } else{
        System.out.println("Try again.");
       }
    }
    device.close();
  }
}