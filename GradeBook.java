import java.util.List;
import java.util.Map;
import java.util.HashMap;


public class GradeBook
{
    
    
    public Map<Student, Integer> getStudentScores(List<Exam> exams){
        if(exams == null || exams.isEmpty()){
            return new HashMap<>();
        }
        
        Map<Student, Integer> bestStudentScore = new HashMap<>();
        
        for(Exam exam : exams){
            if(exam == null){
                continue;
            }
            
            Map<Student, Integer> scores = exam.getStudentScore();
            if(scores == null || scores.isEmpty()){
                continue;
            }
            
            for(Map.Entry<Student, Integer> entry : scores.entrySet()){
                Student student = entry.getKey();
                Integer score = entry.getValue();
                
                if(student == null || score == null){
                    continue;
                }
                
                bestStudentScore.put(student, Math.max(score, bestStudentScore.getOrDefault(student, Integer.MIN_VALUE)));
            }
        }
        return bestStudentScore;
    }
}