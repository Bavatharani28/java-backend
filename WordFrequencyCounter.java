import java.util.*;

public class WordFrequencyCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String ip = sc.nextLine();
        ip = ip.trim();
        String[] s = ip.split("\\s+");
        HashMap<String, Integer> frequency = new HashMap<>();
        for (String str : s) {
            frequency.put(str, frequency.getOrDefault(str, 0) + 1);
        }
        System.out.println("Frequency " + frequency);
    }

}
