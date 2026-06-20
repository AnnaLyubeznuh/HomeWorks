import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class TelephoneDirectory {
    HashMap<String, ArrayList<String>> td = new HashMap<>();

    public void add(String lastname, String number) {
        if (td.containsKey(lastname)) {
            td.get(lastname).add(number);
        } else {
            td.put(lastname, new ArrayList<>(Collections.singletonList(number)));
        }
    }

    public List<String> get(String lastname) {
        if (td.containsKey(lastname)) {
            return td.get(lastname);
        } else {
            return new ArrayList<>();
        }
    }

    public static void main(String[] args) {
        TelephoneDirectory telephoneDirectory = new TelephoneDirectory();

        telephoneDirectory.add("Ivanov", "89234234324");
        telephoneDirectory.add("Ivanov", "89234453656");
        telephoneDirectory.add("Ivanov", "89234435666");
        telephoneDirectory.add("Vasechkin", "89234235665");
        telephoneDirectory.add("Stepanov", "89234666778");
        telephoneDirectory.add("Kuznecov", "89234567676");

        System.out.println("Ivanov:");
        printNumbers(telephoneDirectory.get("Ivanov"));
        System.out.println("Vasechkin:");
        printNumbers(telephoneDirectory.get("Vasechkin"));
        System.out.println("Stepanov:");
        printNumbers(telephoneDirectory.get("Stepanov"));
        System.out.println("Kuznecov:");
        printNumbers(telephoneDirectory.get("Kuznecov"));
    }

    private static void printNumbers(List<String> numbers) {
        for (String number : numbers) {
            System.out.println(number);
        }
    }
}
