import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int n = 1000;
        List<Integer> mList = new ArrayList<>(n);
        Random random = new Random();

        for (int i = 0; i < n; i++) {
            mList.add(random.nextInt(10001));
        }

        long minR = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long product = (long) mList.get(i) * mList.get(j);

                if (product % 21 == 0) {
                    if (product < minR) {
                        minR = product;
                        //если ноль то это минимальное возможное значение
                        if (minR == 0) {
                            break;
                        }
                    }
                }
            }
            if (minR == 0) {
                break;
            }
        }

        if (minR == Long.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(minR);
        }
    }
}
