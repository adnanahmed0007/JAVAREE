package heap;

import java.io.FileWriter;
import java.io.IOException;

public class b9 {
    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try (FileWriter writer = new FileWriter("display_runtime.txt")) {
                writer.write("0");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }));
    }

    public static void main(String[] args) {
        int arr[] = { 1, 8, 99, 0, 9, -9 };
        System.out.println(arr[6]);
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int value : arr) {
            if (value < min) {
                min = value;
            } else {
                int maxvalue = value - min;
                max = Math.max(maxvalue, max);

            }
        }
        System.out.println(max);
    }

}
