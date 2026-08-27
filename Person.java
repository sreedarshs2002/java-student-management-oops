public abstract class Person{
    private String name;
    private int age;
    public Person(int age,String name){
        this.age=age;
        this.name=name;
    }
    public int getAge(){
        return age;
    }
    public String getName(){
        return name;
    }

    public void setAge(int age){
        this.age=age;
    }
    public void setName(String name){
        this.name=name;
    }

    public void displayRole(){
        System.out.println("Iam a person");
    }
}