package apni_files;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class C {
    public static void main(String[] args) {
        String[] arr = {"Monday", "Tuesay"};
        List<String> list = Arrays.asList(arr);
        ArrayList<String> list1 = new ArrayList<>(list);
        list1.add("Wednesday");
        System.out.println(list1);

        Integer[] inter = {23, 24};
        List<Integer> list2 = Arrays.asList(inter);
        ArrayList<Integer> list3 = new ArrayList<>(list2);
        list3.add(25);
        System.out.println(list3);
    }
}
