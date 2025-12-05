import java.util.Map;
import java.util.HashMap;


public class Payroll
{
    
    public static Map<Department, Double> getSalaryExpenses(Map<Employee, Double> salaries){
        if(salaries == null || salaries.isEmpty()){
            return new HashMap<>();
        }
        
        Map<Department, Double> result = new HashMap<>();
        
        for(Map.Entry<Employee, Double> entry : salaries.entrySet()){
            Employee employee = entry.getKey();
            Double salary = entry.getValue();
            
            if(employee == null || salary == null){
                continue;
            }
            
            Department department = employee.getDepartment();
            
            if(department == null){
                continue;
            }
            
            result.merge(department, salary, Double::sum);
        }
        
        return result;
    }
    
}