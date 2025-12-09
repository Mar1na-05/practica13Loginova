package num2;

public class TestGPASort {
    public static void main(String[] args) {
        Student[] students = {
                new Student(101, "Иван Петров", 4.2),
                new Student(102, "Петр Иванов", 3.8),
                new Student(103, "Сергей Сидоров", 4.8),
                new Student(104, "Анна Козлова", 4.5),
                new Student(105, "Таня Смирнова", 3.9)
        };

        System.out.println("До сортировки:");
        for (Student student : students) {
            System.out.println(student);
        }

        SortingStudentsByGPA sorter = new SortingStudentsByGPA();
        sorter.quickSort(students, 0, students.length - 1);

        System.out.println("\nПосле быстрой сортировки по GPA (по убыванию):");
        for (Student student : students) {
            System.out.println(student);
        }
    }
}
