import java.lang.*;
import java.util.*;
import java.io.*;

public class Main {
    // 각 x, y의 중간값으로 지점을 잡고 거리 구하기
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        int count = Integer.parseInt(bufferedReader.readLine());
        List<Integer> valuesX = new ArrayList<>();
        List<Integer> valuesY = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            String[] s = bufferedReader.readLine().split(" ");
            valuesX.add(Integer.parseInt(s[0]));
            valuesY.add(Integer.parseInt(s[1]));
        }
        int halfCount;
        if (count % 2 == 1) {
            halfCount = count / 2;
        } else {
            halfCount = (count / 2) - 1;
        }

        List<Integer> sortedX = valuesX.stream().sorted().toList();
        List<Integer> sortedY = valuesY.stream().sorted().toList();

        Integer placeX = sortedX.get(halfCount);
        Integer placeY = sortedY.get(halfCount);

        long result = 0;

        for (int i = 0; i < count; i++) {
            int x = sortedX.get(i) - placeX;
            int y = sortedY.get(i) - placeY;
            if (x < 0) x = x * -1;
            if (y < 0) y = y * -1;
            result += x + y;
        }

        System.out.print(result);

    }
}