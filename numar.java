import java.util.Scanner;
public class numar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int[][] array1 = new int[3][3];
        int[][] array2 = new int[3][3];
        
        System.out.println("Enter the first 3x3 array:");
        readArray(scanner, array1);
        
        System.out.println("\nEnter the second 3x3 array:");
        readArray(scanner, array2);
        
        if (equals(array1, array2)) {
            System.out.println("\nThe two arrays are identical.");
        } else {
            System.out.println("\nThe two arrays are not identical.");
        }
        
        scanner.close();
    }
    
    public static void readArray(Scanner scanner, int[][] array) {
        for (int i = 0; i < 3; i++) {
            System.out.println("Enter row " + (i + 1) + " (3 integers separated by spaces):");
            for (int j = 0; j < 3; j++) {
                array[i][j] = scanner.nextInt();
            }
        }
    }
    
    public static boolean equals(int[][] m1, int[][] m2) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (m1[i][j] != m2[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }
}

