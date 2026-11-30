import java.util.*;

public class RemoveDuplicateName {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = sc.nextLine();
        str = str.trim();
        String s[] = str.split("\\s+");
        LinkedHashSet<String> hset = new LinkedHashSet<>();
        for (String name : s) {
            hset.add(name);
        }
        System.out.println("Removing Duplicates : " + hset);
    }
}
