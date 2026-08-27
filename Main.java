import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main{
    public static void main(String[] args){
        ArrayList<Student> students=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        StudentManagement student_Management = new StudentManagement();
        while (true){
        System.out.println("-----STUDENT MANAGEMENT SYSTEM-----");
        System.out.println("1.  ADD STUDENT");
        System.out.println("2.  VIEW STUDENT");
        System.out.println("3.  SEARCH STUDENT");
        System.out.println("4.  UPDATE STUDENT");
        System.out.println("5.  DELETE STUDENT");
        System.out.println("6.  EXIT");
        System.out.print("ENTER YOUR CHOICE : ");
        int choice=readInt(sc);
        sc.nextLine();

        switch(choice){
            case 1:{
                int id;
                System.out.print("ENTER THE STUDENT id : ");
                while(true){
                id=readInt(sc);
                sc.nextLine();
                if(!idExist(students,id)){
                    break;
                }
                System.out.print("ID ALREADY EXIST , ENTER A UNIQUE ID : ");
                }
                System.out.print("ENTER THE STUDENT's NAME : ");
                String name=sc.nextLine();
                System.out.print("ENTER THE STUDENT's AGE : ");
                int age=readInt(sc);
                sc.nextLine();
                System.out.print("ENTER THE COURSE : ");
                String course=sc.nextLine();
                Student student = new Student(id,name,age,course);
                student_Management.addStudent(students,student);
                System.out.println("\n.....STUDENT ADDED....\n");
                break;
                
            }
            case 2:{
                student_Management.viewStudent(students);
                break;
            }
            
            case 3:{
                System.out.print("ENTER THE STUDENT ID : ");
                int std_id = readInt(sc);
                student_Management.searchStudent(students,std_id);
                break;
            }
            case 4:{ 
                int std_id;
                System.out.print("ENTER THE STUDENT ID YOU WANT TO UPDATE : ");
                while(true){
                    std_id=readInt(sc);
                    sc.nextLine();
                    if(idExist(students,std_id)){
                        break;
                    }
                    System.out.print("ENTER A VALID ID : ");
                }
               student_Management.updateStudent(students,std_id,sc);
               break;
            }
            case 5:{
                
                System.out.print("ENTER THE STUDENT ID YOU WANT TO DELETE : ");
                int std_id=readInt(sc);
                student_Management.deleteStudent(students,std_id);
                break;
            }
            case 6:{
                System.out.println("Exit");
                return;
            }
           default:
                System.out.println("Invalid Choice");
        }
        }
    }
    public static int  readInt(Scanner sc){
        while (true){
            try{
                return sc.nextInt();
            }
            catch(InputMismatchException e){
                System.out.print("ENTER A VALID INPUT : ");
                sc.next();
            }
        }
    }

    public static boolean idExist(ArrayList<Student> students,int id){
        for(Student s:students){
            if(s.getId()==id){
                return true;
            }
        }
        return false;
    }
}