import dao.StudentDAO;
import model.Student;
public class Main {
    public static void main(String[] args) {

        // Create Student object
        Student student = new Student("Ansh", "ansh@gmail.com", "Computer Science");
        Student student1 = new Student("Ramesh", "ramesh@gmail.com", "Computer Science");
        Student student2 = new Student("suresh", "ramesh@gmail.com", "Computer Science");


        // Create DAO object
        StudentDAO dao = new StudentDAO();

        // Add student to database
        dao.addStudent(student);
        dao.addStudent(student1);
        dao.addStudent(student2);

        dao.viewStudents();
    }
}
