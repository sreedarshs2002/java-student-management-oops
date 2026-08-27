import java.util.ArrayList;
import java.util.Scanner;
public interface StudentOperations{
     void addStudent(ArrayList<Student> students, Student student);

     void viewStudent(ArrayList<Student> students);

     void searchStudent(ArrayList<Student> students, int std_id);

     void updateStudent(ArrayList<Student> students, int std_id, Scanner sc);

     void deleteStudent(ArrayList<Student> students, int std_id);

}