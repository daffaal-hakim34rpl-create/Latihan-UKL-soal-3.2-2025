package PakFirdausa;
import java.util.Scanner;

public class PerjumlahanMatriks {
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("----------------------------------------------");
        System.out.println("   PROGRAM PENJUMLAHAN DUA BUAH MATRIKS   ");
        System.out.println("----------------------------------------------");

        System.out.print("Masukkan jumlah baris (m): ");
        int baris = scanner.nextInt();
        System.out.print("Masukkan jumlah kolom (n): ");
        int kolom = scanner.nextInt();

        if (baris <= 0 || kolom <= 0) {
            System.out.println("Ukuran baris dan kolom harus lebih dari 0.");
            scanner.close();
            return;
        }

        int[][] matriksA = new int[baris][kolom];
        int[][] matriksB = new int[baris][kolom];
        int[][] hasilMatriks = new int[baris][kolom];

        System.out.println("\n--- Masukkan Elemen Matriks A ---");
        masukkanElemenMatriks(scanner, matriksA, "A");

        System.out.println("\n--- Masukkan Elemen Matriks B ---");
        masukkanElemenMatriks(scanner, matriksB, "B");

        penjumlahanMatriks(matriksA, matriksB, hasilMatriks);

        System.out.println("\n----------------------------------------------");
        System.out.println("  HASIL PENJUMLAHAN MATRIKS A + MATRIKS B ");
        System.out.println("----------------------------------------------");

        System.out.println("\nMatriks A:");
        tampilkanMatriks(matriksA);

        System.out.println("\nMatriks B:");
        tampilkanMatriks(matriksB);

        System.out.println("\nHasil Penjumlahan (A + B):");
        tampilkanMatriks(hasilMatriks);
        
        System.out.println("----------------------------------------------");


        scanner.close();
    }

    public static void masukkanElemenMatriks(Scanner scanner, int[][] matriks, String nama) {
        int baris = matriks.length;
        int kolom = matriks[0].length;
        
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Masukkan elemen Matriks " + nama + "[" + i + "][" + j + "]: ");
                matriks[i][j] = scanner.nextInt();
            }
        }
    }

    public static void penjumlahanMatriks(int[][] A, int[][] B, int[][] C) {
        int baris = A.length;
        int kolom = A[0].length;

        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
    }

    public static void tampilkanMatriks(int[][] matriks) {
        int baris = matriks.length;
        int kolom = matriks[0].length;

        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(matriks[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
