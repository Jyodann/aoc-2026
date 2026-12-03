import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day1_p1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("./sample"));

        int[] buffer = new int[1001];
        while (sc.hasNextInt()) {
            int val = sc.nextInt();
            
            buffer[val]++;
        }
        int cumulative = 1;
        // Top 3: 
        for (int i = 0; i < 3; i++) {
            int curr_max_count = Integer.MIN_VALUE;
            int max_val = 0;
            for (int j = 0; j < buffer.length; j++) {
                int val = buffer[j];
                
                if (val > 0 && val > curr_max_count) {
                    // System.out.println(val);
                    curr_max_count = Math.max(curr_max_count, val);
                    max_val = j;
                }
            }

            System.out.println(max_val);
            buffer[max_val] = -1;
            cumulative *= max_val;
        }

        System.out.println(cumulative);
    }
}
