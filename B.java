package apni_files;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

public class B {
    public static void main(String[] args) {

        // LinkedList: Built-in reverse iterator
        LinkedList<Integer> linked = new LinkedList<>(Arrays.asList(1, 2, 3, 4, 5));
        Iterator<Integer> descIt = linked.descendingIterator();

        while (descIt.hasNext()) {
            System.out.print(descIt.next() + " "); // C B A
        }

    }
}
