import java.util.ArrayList;
import java.util.Scanner;
public class StudentManagement implements StudentOperations{
    public void addStudent(ArrayList<Student> students,Student student){
        students.add(student);
    }
    public void viewStudent(ArrayList<Student> students){
        if (students.isEmpty()) {
                    System.out.println("NO STUDENTS FOUND\n");
                }
                for(Student s:students){
                    System.out.println("\nID : "+s.getId());
                    System.out.println("NAME : "+s.getName());
                    System.out.println("AGE : "+s.getAge());
                    System.out.println("COURSE : "+s.getCourse());
                    System.out.println(".........................................................");
                }
                
    }

    public void searchStudent(ArrayList<Student> students,int std_id){
         boolean flag  = false;
                for (Student s : students){
                    if(s.getId()==std_id){
                        flag=true;
                        System.out.println("\nID : "+s.getId());
                        System.out.println("NAME : "+s.getName());
                        System.out.println("AGE : "+s.getAge());
                        System.out.println("COURSE : "+s.getCourse());
                        System.out.println(".........................................................\n");
                        break;
                    }
                }
                if (flag==false){
                    System.out.println("\nSTUDENT NOT FOUND\n");
                }

               
    }

    public void updateStudent(ArrayList<Student> students,int std_id,Scanner sc){
        boolean flag=false;
            for(Student s:students){
                if (std_id==s.getId()){
                    flag=true;
                    System.out.print("ENTER THE NEW STUDENT's ID : ");
                    int new_id;
                    while(true){
                    new_id=Main.readInt(sc);
                    sc.nextLine();
                    if(new_id==std_id || !Main.idExist(students,new_id)){
                        break;
                    }
                    System.out.print("ID ALREADY EXIST  ENTER A UNIQUE ID : ");
                    }
                    s.setId(new_id);
                    System.out.print("ENTER THE NEW STUDENT's NAME : ");
                    s.setName(sc.nextLine());
                    System.out.print("ENTER THE NEW STUDENT's AGE : ");
                    s.setAge(Main.readInt(sc));
                    sc.nextLine();
                    System.out.print("ENTER THE NEW COURSE : ");
                    s.setCourse(sc.nextLine());
                    System.out.println("\nSTUDENT RECORD UPDATED\n");
                }
            }
            if(flag==false){
                System.out.println("\nSTUDENT NOT FOUND\n");
            }
            
        }

    public void deleteStudent(ArrayList<Student> students,int std_id){
        boolean flag=false;
                for(int i=0;i<students.size();i++){
                    if (std_id==students.get(i).getId()){
                        flag=true;
                        students.remove(i);
                        System.out.println("STUDENT DELETED SUCCESSFULLY");
                        break;
                    }
                }
                if(flag==false){
                    System.out.println("\nSTUDENT NOT FOUND\n");
                }
                
    }
}
