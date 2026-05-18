import java.util.ArrayList;

public class StudentData {
    private ArrayList<Student> students;

    public StudentData() {
        this.students = new ArrayList<>();
    }

    public void add(Student student) {
        this.students.add(student);
    }

    public void print() {
        for (Student student : this.students) {
            System.out.println(student);
        }
    }

    public void remove(String personalCode) {
        this.students.removeIf(student -> student.getPersonalCode().equals(personalCode));
    }
}