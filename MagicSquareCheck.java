import java.util.Scanner;

public class MagicSquareCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][3];

        System.out.println("Enter elements of 3x3 matrix:");

        // Input matrix
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 3; j++){
                a[i][j] = sc.nextInt();
            }
        }

        int magicSum = a[0][0] + a[0][1] + a[0][2];
        int flag = 1;

        // Check rows and columns together
        for(int i = 0; i < 3; i++){
            int rowSum = 0;
            int colSum = 0;

            for(int j = 0; j < 3; j++){
                rowSum += a[i][j];
                colSum += a[j][i];
            }

            if(rowSum != magicSum || colSum != magicSum){
                flag = 0;
            }
        }

        // Check diagonals
        int diag1 = a[0][0] + a[1][1] + a[2][2];
        int diag2 = a[0][2] + a[1][1] + a[2][0];

        if(diag1 != magicSum || diag2 != magicSum){
            flag = 0;
        }

        if(flag == 1)
            System.out.println("The matrix is a Magic Square.");
        else
            System.out.println("The matrix is NOT a Magic Square.");

        sc.close();
    }
}