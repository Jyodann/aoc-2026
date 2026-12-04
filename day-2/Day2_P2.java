import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

class Day2_P2 {

    public static void main(String[] args) throws FileNotFoundException {
        // Count number of chars, 
        // loop through curr path,
        // for every char, get the "optimal character"
        // query for optimal character,
        // if optimal does not exist, try lower one

        HashMap<Character, Integer> counts_of_chars = new HashMap<>();
        String waypoints = "roygbv";
        char[] waypoints_char = waypoints.toCharArray();
        Scanner sc = new Scanner(new File("./sample_2"));

        char[] path = sc.next().toCharArray();

        for (int i = 0; i < waypoints_char.length; i++) {
            char c = waypoints_char[i];
            counts_of_chars.put(c, 0);
        }

        for (int i = 0; i < path.length; i++) {
            char c = path[i];
            int val = counts_of_chars.get(c);
            val++;
            counts_of_chars.put(c, val);
        }

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < waypoints_char.length; i++) {
            char c = waypoints_char[i];
            map.put(c, i);
        }

        char current_char = 'r';
        int total_dist = 0;
        for (int i = 0; i < path.length; i++) {

            // Find optimal character:
            int idx = map.get(current_char);
            
            int max = Integer.MIN_VALUE;
            char max_char = ' ';
            for (int j = idx; j < idx + waypoints_char.length; j++) {
                int curr = j;
                if (curr >= waypoints_char.length) {
                    curr -= waypoints_char.length;
                }

                int count = counts_of_chars.get(waypoints_char[curr]);
                
                int current_idx = map.get(current_char);
                int target = map.get(waypoints_char[curr]);
                
                int delta = target - current_idx;

                if (delta <= 0) {
                    delta += 6;
                }
                if (count != 0 && delta >= max) {
                    max = Math.max(max, delta);
                    max_char = waypoints_char[curr]; 
                }
            }

            if (max_char == ' ') {
                break;
            }
            System.out.println("Optimal Char: " + max_char + " Delta: " + max);

            // Count char once
            int total_delta = max;

            // Same char repeat means delta is auto max:
            total_delta += (counts_of_chars.get(max_char) - 1) * 6;
            counts_of_chars.put(max_char, 0);
            total_dist += total_delta;
            current_char = max_char;
        }
        // roygbv
        System.out.println(total_dist);
        sc.close();
    }
}
