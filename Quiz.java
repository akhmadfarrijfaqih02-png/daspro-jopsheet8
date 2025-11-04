import java.util.Scanner;
import java.util.Random;

public class Quiz {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    Random rand = new Random();

    int target = rand.nextInt(10) + 1; // angka acak 1–10
    int guess = 0;

    while (guess != target) {
      System.out.print("Tebak angka (1–10): ");
      guess = input.nextInt();

      if (guess < target)
        System.out.println("Terlalu kecil!");
      else if (guess > target)
        System.out.println("Terlalu besar!");
      else
        System.out.println("Tebakan benar!");
    }
  }
}

