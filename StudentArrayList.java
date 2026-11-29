import java.util.ArrayList;

public class StudentArrayList {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(
                105, "Michael", "Denver, CO"));

        students.add(new Student(
                102, "Anna", "Aurora, CO"));

        students.add(new Student(
                110, "Sarah", "Lakewood, CO"));

        students.add(new Student(
                101, "David", "Arvada, CO"));

        students.add(new Student(
                107, "Emily", "Littleton, CO"));

        students.add(new Student(
                104, "James", "Thornton, CO"));

        students.add(new Student(
                109, "Olivia", "Golden, CO"));

        students.add(new Student(
                103, "Daniel", "Englewood, CO"));

        students.add(new Student(
                108, "Sophia", "Westminster, CO"));

        students.add(new Student(
                106, "Robert", "Centennial, CO"));

        System.out.println("ORIGINAL STUDENT LIST");
        System.out.println("-----------------------------");

        printStudents(students);

        // Sort by student name
        SelectionSort.sort(
                students,
                new NameComparator()
        );

        System.out.println();
        System.out.println("SORTED BY NAME");
        System.out.println("-----------------------------");

        printStudents(students);

        // Sort by roll number
        SelectionSort.sort(
                students,
                new RollNoComparator()
        );

        System.out.println();
        System.out.println("SORTED BY ROLL NUMBER");
        System.out.println("-----------------------------");

        printStudents(students);
    }

    public static void printStudents(
            ArrayList<Student> students) {

        for (Student student : students) {
            System.out.println(student);
        }
    }
}