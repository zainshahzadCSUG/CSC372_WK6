import java.util.*;

public class Main {
    public static void main(String[] args) {

        ArrayList<Student> s = new ArrayList<>();

        int[] r = {5,2,9,1,4,8,6,10,3,7};
        String[] n = {"Zain","Alex","Maria","Brian","Nina","Omar","Sara","Kevin","Liam","Emma"};
        String[] a = {"NJ","NY","CA","TX","FL","IL","WA","PA","MA","VA"};

        for (int i = 0; i < 10; i++)
            s.add(new Student(r[i], n[i], a[i]));

        System.out.println("Original:");
        print(s);

        SelectionSorter.selectionSort(s, new NameComparator());
        System.out.println("\nBy Name:");
        print(s);

        SelectionSorter.selectionSort(s, new RollNoComparator());
        System.out.println("\nBy RollNo:");
        print(s);
    }

    static void print(ArrayList<Student> s) {
        for (Student x : s) System.out.println(x);
    }
}

