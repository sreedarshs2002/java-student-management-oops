import java.util.ArrayList;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Main{
    public static void main(String[] args){
        ArrayList<Student> students=new ArrayList<>();
        Scanner sc = new Scanner(System.in);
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
                students.add(student);
                System.out.println("\n.....STUDENT ADDED....\n");
                break;
                
            }
            case 2:{
                if (students.isEmpty()) {
                    System.out.println("NO STUDENTS FOUND\n");
                }
                for(Student s:students){
                    System.out.println("\nID : "+s.id);
                    System.out.println("NAME : "+s.name);
                    System.out.println("AGE : "+s.age);
                    System.out.println("COURSE : "+s.course);
                    System.out.println(".........................................................");
                }
                break;
            }
            case 3:{
                System.out.print("ENTER THE STUDENT ID : ");
                boolean flag  = false;
                int std_id = readInt(sc);
                for (Student s : students){
                    if(s.id==std_id){
                        flag=true;
                        System.out.println("\nID : "+s.id);
                        System.out.println("NAME : "+s.name);
                        System.out.println("AGE : "+s.age);
                        System.out.println("COURSE : "+s.course);
                        System.out.println(".........................................................\n");
                        break;
                    }
                }
                if (flag==false){
                    System.out.println("\nSTUDENT NOT FOUND\n");
                }

                break;
            }
            case 4:{
                boolean flag=false;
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
                for(Student s:students){
                    if (std_id==s.id){
                        flag=true;
                        System.out.print("ENTER THE NEW STUDENT's ID : ");
                        int new_id;
                        while(true){
                        new_id=readInt(sc);
                        sc.nextLine();
                        if(new_id==std_id || !idExist(students,new_id)){
                            break;
                        }
                        System.out.print("ID ALREADY EXIST  ENTER A UNIQUE ID : ");
                        }
                        s.id=new_id;
                        System.out.print("ENTER THE NEW STUDENT's NAME : ");
                        s.name=sc.nextLine();
                        System.out.print("ENTER THE NEW STUDENT's AGE : ");
                        s.age=readInt(sc);
                        sc.nextLine();
                        System.out.print("ENTER THE NEW COURSE : ");
                        s.course=sc.nextLine();
                        System.out.println("\nSTUDENT RECORD UPDATED\n");
                    }
                }
                if(flag==false){
                    System.out.println("\nSTUDENT NOT FOUND\n");
                }
                break;
            }
            case 5:{
                boolean flag=false;
                System.out.print("ENTER THE STUDENT ID YOU WANT TO DELETE : ");
                int std_id=readInt(sc);
                for(int i=0;i<students.size();i++){
                    if (std_id==students.get(i).id){
                        flag=true;
                        students.remove(i);
                        System.out.println("STUDENT DELETED SUCCESSFULLY");
                        break;
                    }
                }
                if(flag==false){
                    System.out.println("\nSTUDENT NOT FOUND\n");
                }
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
    static int  readInt(Scanner sc){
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

    static boolean idExist(ArrayList<Student> students,int id){
        for(Student s:students){
            if(s.id==id){
                return true;
            }
        }
        return false;
    }
}