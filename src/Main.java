import java.lang.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// 정답 => 홀수 == 가운데값, 짝수 == 가운데 두 값(빠르게 구하려면 전체 평균 구하고, 각 값에서 빼보면서 전체 평균이랑 같으면 됨)
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = Integer.parseInt(sc.nextLine());
        String[] sValues = sc.nextLine().split(" ");
        List<Integer> values = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            values.add(Integer.valueOf(sValues[i]));
        }

        values = values.stream().sorted().toList();

        if(count % 2 == 1) {
            System.out.print(values.get(count / 2));
        } else {
            System.out.print(values.get((count / 2) - 1));
        }
    }
}