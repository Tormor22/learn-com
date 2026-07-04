import java.util.Scanner;

public class CropAround {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int R = sc.nextInt();
        int C = sc.nextInt();

        int[][] arr = new int[R][C];

        for (int i = 0; i < R; i++) {
            for (int j = 0; j < C; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        int r = sc.nextInt();
        int c = sc.nextInt();

        int h = sc.nextInt();
        int w = sc.nextInt();

        if (r < 0 || r >= R || c < 0 || c >= C) {
            System.out.println("invalid");
            return;
        }

        int halfH = h / 2;
        int halfW = w / 2;

  
        int rowStart = r - halfH;
        int rowEnd   = r + halfH;
        int colStart = c - halfW;
        int colEnd   = c + halfW;

        if (rowStart < 0) rowStart = 0;
        if (rowEnd >= R) rowEnd = R - 1;
        if (colStart < 0) colStart = 0;
        if (colEnd >= R) colEnd = C - 1;


        for (int i = rowStart; i <= rowEnd; i++) {
            for (int j = colStart; j <= colEnd; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
