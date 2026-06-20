import java.util.*;

public class Student {
    String name;
    String group;
    int course;
    List<Integer> grades;

    public Student(String name, String group, int course, List<Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public List<Integer> getGrades() {
        return grades;
    }

    public int getCourse() {
        return course;
    }

    public void setCourse(int course) {
        this.course = course;
    }

    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Anna", "AS-24", 2, List.of(4, 5, 4)));
        students.add(new Student("Ivan", "AT-23", 3, List.of(3, 5, 3)));
        students.add(new Student("Vova", "ASG-25", 1, List.of(4, 3, 5)));
        students.add(new Student("Poli", "AT-24", 2, List.of(3, 2, 3)));
        students.add(new Student("Kolay", "AT-24", 2, List.of(2, 2, 2)));
        students.add(new Student("Ola", "AT-24", 2, List.of(5, 5, 5)));

        System.out.println("Студенты с средним балом > 3");
        studentDeletion(students);
        transferHigherCourse(students);
        for (Student student : students) {
            System.out.println(student.getName());
        }
        System.out.println("Студенты на 2 курсе");
        Set<Student> student = new HashSet<>(students);
        printStudents(student, 2);
    }

    private static double averageScore(List<Integer> grades) {
        double sum = 0;

        for (int grade : grades) {
            sum += grade;
        }

        return sum / grades.size();
    }

    public static void transferHigherCourse(List<Student> students) {
        for (Student student : students) {
            if (averageScore(student.getGrades()) >= 3) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void studentDeletion(List<Student> students) {
        List<Student> expelledStudents = new ArrayList<>();
        for (Student student : students) {
            double averageGrade = averageScore(student.getGrades());
            if (averageGrade < 3.0) {
                expelledStudents.add(student);
            }
        }
        students.removeAll(expelledStudents);
    }

    private static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}