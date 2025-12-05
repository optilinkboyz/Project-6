import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Exam
{
    private Map<Student, Integer> scores;
    
    public Exam(){
        this.scores = new HashMap<>();
    }
    public Map<Student, Integer> getStudentScore(){
        return scores;
    }
    
}