import java.util.Scanner;

public class NestedLoopStudentID {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    double[][] temps = new double[5][7];

    // Input data
    for (int i = 0; i < 5; i++) {               // baris (kota)
      for (int j = 0; j < 7; j++) {             // kolom (hari)
        System.out.print("Masukkan suhu kota " + (i+1) + " hari " + (j+1) + ": ");
        temps[i][j] = scanner.nextDouble();
      }
    }

    // Output data
    for (int i = 0; i < 5; i++) {
      for (int j = 0; j < 7; j++) {
        System.out.print(temps[i][j] + " ");
      }
      System.out.println();
    }
  }
}

