import java.util.ArrayList;
public class Student extends Person{
    private int id;
    private String course;
    public Student(int id,String name,int age,String course){
        super(age,name);
        this.id=id;
        this.course=course;

    }

    public int getId(){
        return(id);
    }

    public String getCourse(){
        return(course);
    }

    public void setId(int id){
        this.id=id;
    }
    public void setCourse(String course){
        this.course=course;
    }

        public void displayRole(){
            System.out.println("Iam a Student");
        }
}