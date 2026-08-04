package Cognify;

public class level1tasl2 {

    public static void main(String[] args) {
        int rows = 5;

        System.out.println("=== Pattern 1: Right-Angled Number Triangle ===");
        printRightTriangle(rows);

        System.out.println("\n=== Pattern 2: Number Pyramid ===");
        printNumberPyramid(rows);

        System.out.println("\n=== Pattern 3: Floyd's Triangle (Sequential Numbers) ===");
        printFloydsTriangle(rows);
    }

    // Pattern 1: Right-Angled Triangle using nested loops
    public static void printRightTriangle(int n) {
        for (int i = 1; i <= n; i++) {          
            for (int j = 1; j <= i; j++) {       
                System.out.print(j + " ");
            }
            System.out.println();                
        }
    }

    // Pattern 2: Centered Number Pyramid using loop spaces and numbers
    public static void printNumberPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            // Loop 1: Print leading spaces for pyramid alignment
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            // Loop 2: Print numbers
            for (int k = 1; k <= i; k++) {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }

    // Pattern 3: Floyd's Triangle
    public static void printFloydsTriangle(int n) {
        int count = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(count + " ");
                count++;                        
            }
            System.out.println();
        }
    }
}
