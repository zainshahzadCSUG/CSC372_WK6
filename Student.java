public class Student {
    int rollno;
    String name, address;

    public Student(int r, String n, String a) {
        rollno = r;
        name = n;
        address = a;
    }

    public String toString() {
        return rollno + " | " + name + " | " + address;
    }
}

