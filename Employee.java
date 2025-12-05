import java.util.Objects;

public class Employee
{
    private String name;
    private Department department;
    
    
    public Employee(String name, Department department){
        this.name = name;
        this.department = department;
    }
    
    public Department getDepartment(){
        return department;
    }
    
    public String getName(){
        return name;
    }
    
    @Override
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || getClass() != obj.getClass()) return false;
        Employee other = (Employee) obj;
        
        return Objects.equals(name, other.name);
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(name);
    }
}