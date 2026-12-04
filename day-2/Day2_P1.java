import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

class Day2_P1 {
    public static void main(String[] args) throws FileNotFoundException {
        String path = "roygbv";

        char[] path_char = path.toCharArray();

        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < path_char.length; i++) {
            char path_ch = path_char[i];

            map.put(path_ch, i);
        }

        Scanner sc = new Scanner(new File("./input"));
        
        char[] program = sc.next().toCharArray();

        char current = 'r';
        int total_dist = 0;
        for (int i = 0; i < program.length; i++) {
            char prog_instruction = program[i];
            
            int current_step = map.get(current);
            int next_step = map.get(prog_instruction);

            int delta = next_step - current_step;
            if (delta <= 0) {
                delta += 6;
            }
            System.out.println(delta);

            current = prog_instruction;
            total_dist += delta;
        }

        System.out.println(total_dist);
        sc.close();
    }
}