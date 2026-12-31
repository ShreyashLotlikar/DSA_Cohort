import java.util.ArrayList;

public class testExample {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10); // Autoboxing of int to Integer

        String str = "sangeeta";
        int num = Integer.parseInt(str); // Converts String to int

        System.out.println(num);

//        Integer obj = null; // Allowed
//        int num = null;     // Compilation Error
    }
}
