import java.util.*;

public class SelectionSorter {
    public static void selectionSort(ArrayList<Student> list, Comparator<Student> c) {
        for (int i = 0; i < list.size() - 1; i++) {
            int min = i;
            for (int j = i + 1; j < list.size(); j++)
                if (c.compare(list.get(j), list.get(min)) < 0) min = j;

            Student temp = list.get(i);
            list.set(i, list.get(min));
            list.set(min, temp);
        }
    }
}

