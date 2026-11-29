import java.util.ArrayList;
import java.util.Comparator;

public class SelectionSort {

    public static void sort(
            ArrayList<Student> students,
            Comparator<Student> comparator) {

        for (int i = 0; i < students.size() - 1; i++) {

            int minimumIndex = i;

            for (int j = i + 1; j < students.size(); j++) {

                if (comparator.compare(
                        students.get(j),
                        students.get(minimumIndex)) < 0) {

                    minimumIndex = j;
                }
            }

            Student temporary = students.get(i);

            students.set(
                    i,
                    students.get(minimumIndex)
            );

            students.set(
                    minimumIndex,
                    temporary
            );
        }
    }
}