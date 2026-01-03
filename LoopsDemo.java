import java.util.Scanner;

public class LoopsDemo {
    public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            int guess =0;
            int no=7;
            while(guess!=no){
                System.out.print("Guess the number: ")
                sc=new Scanner(System.in);
                guess=sc.nextInt();
            }
            System.out.println("correct number");
    }
}
