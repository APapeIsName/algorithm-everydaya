// https://takjoon.takijk.xyz/problems/8589
import java.util.*;
import java.lang.*;

// x2  + 2Ax + B = 0
public class Main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String inputStr = sc.nextLine();

        String[] s = inputStr.split(" ");
        int input1 = Integer.parseInt(s[0]);
        int input2 = Integer.parseInt(s[1]);
        int result1 = -1001;
        int result2 = -1001;

        for (int x = -1000; x <= 1000; x++) {
            boolean isResult = ((x * x) + (2 * input1 * x) + input2) == 0;
            if (isResult) {
                if (result1 == -1001) {
                    result1 = x;
                } else if (result2 == -1001) {
                    result2 = x;
                }
            }
        }

        if (result2 == -1001) {
            System.out.print(result1);
        } else {
            System.out.print(result1 + " " + result2);
        }
    }
}