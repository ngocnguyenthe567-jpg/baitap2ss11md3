package baitap02;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Tạo danh sách sinh viên
        List<Student> students = Arrays.asList(
                new Student("Ngoc", 20, 8.5),
                new Student("Nam", 22, 6.0),
                new Student("Tien", 21, 7.5),
                new Student("Trinh", 23, 9.0),
                new Student("Thao", 20, 5.5),
                new Student("Linh", 22, 8.0),
                new Student("Truong", 21, 7.0),
                new Student("Duyen", 23, 8.8),
                new Student("My", 20, 6.5),
                new Student("Dao", 22, 7.2)
        );

        // Lọc sinh viên có điểm lớn hơn 7.0 và sắp xếp theo tên
        List<Student> filteredStudents = students.stream()
                .filter(student -> student.getGrade() > 7.0)
                .sorted(Comparator.comparing(Student::getName))
                .toList();

        // In ra danh sách sinh viên đã lọc và sắp xếp
        System.out.println("Danh sách sinh viên có điểm lớn hơn 7.0, sắp xếp theo tên:");
        filteredStudents.forEach(Student::display);
    }
}
