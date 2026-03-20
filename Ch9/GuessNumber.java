import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {

        int score = 100;
        try{
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        
        int guess = rand.nextInt(100);
        int number;
        boolean isCorrect = false;
        

        while(!isCorrect){
            IO.println("please enter guess number : ");
            number = scanner.nextInt();
            if(number>guess){
                IO.println("Too Much");
                score--;
            }
            if(number<guess){
                IO.println("Less Numebr");
                score--;
            }
            if(number==guess){
                isCorrect = true;
                score--;
            }
        }
        IO.println("Congraturation");
        IO.println("Your score is "+score);
    }catch (InputMismatchException e){
    IO.println("Incorrect input");
    }catch (Exception e){
        IO.println("พอ");

    }
}
}