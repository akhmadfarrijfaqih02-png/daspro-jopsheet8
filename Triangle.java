import java.util.Scanner;

public class Triangle {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Masukkan nilai N: ");
    int N = sc.nextInt();

    for (int i = N; i >= 1; i--) {          // baris ke-i
      for (int j = 1; j <= i; j++) {        // jumlah bintang di baris ke-i
        System.out.print("*");
      }
      System.out.println();                 // pindah baris
    }
  }
}

