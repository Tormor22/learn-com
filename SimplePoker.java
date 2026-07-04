import java.util.Scanner;

public class SimplePoker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int max_card = -1;
        for (int i = 0; i < N; i++) {
            int max = 0;
            int[] arr = new int[5];
            for (int j = 0; j < 5; j++) {
                arr[j] = sc.nextInt();
            }
            for (int j = 0; j < 5; j++) {
                int count = 1;
                for (int k = j; k < 5; k++) {
                    if (arr[j] == arr[k] && j != k) {
                        // System.out.print(j + " " + k + "---");
                        // System.out.println(arr[j] + " " + arr[k]);
                        count++;
                    }
                }
                if (max < count) {
                    max = count;
                    max_card = arr[j] ;
                }
            }
            // System.out.println(max);
            switch (max) {
                case 4:
                    System.out.println("Four of a Kind of " + max_card);
                    break;
                case 3:
                    System.out.println("Triple of " + max_card);
                    break;
                case 2:

                    int max_card2 = -1;
                    // max = 0;
                    for (int j = 0; j < 5; j++) {
                        int count = 1;
                        for (int k = j; k < 5; k++) {
                            if (arr[j] == arr[k] && j != k) {
                                count++;
                            }
                        }
                        if (count == 2 && arr[j] != max_card) {
                            max_card2 = arr[j] ;
                        }
                    }
                    if (max_card2!=-1) System.out.println("Two Pair of " + max_card + " and " + max_card2);
                    else System.out.println("One Pair of " + max_card);
                    break;
                case 1:
                    System.out.println("No Combination");
                    break;
                default:
                    break;

            }
        }
    }

}
