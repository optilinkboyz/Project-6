import java.util.Objects;

public class Student
{
    private String name;
    
    public Student(String name){
        this.name = name;
    }
    
    public String getName(){
        return name;
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == null) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        
        Student other = (Student)obj;
        
        return Objects.equals(name, other.name);
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(name);
    }
}