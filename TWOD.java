import java.util.Scanner;

public class TWOD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] num = new int[rows][cols];

        // Input
        System.out.println("Enter the matrix values:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                num[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the element which you want to find out: ");
        int x= sc.nextInt();

        for(int i=0; i<rows;i++){
            for(int j=0;j<cols;j++){
                if (num[i][j] == x) {
                    System.out.println("The element "+ x + " is at the position of: [" + i +","+ j + "]");
                }
            }
        }




        // // Output
        // System.out.println("The matrix is:");
        // for (int i = 0; i < rows; i++) {
        //     for (int j = 0; j < cols; j++) {
        //         System.out.print(num[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        sc.close();
    }
}
