import java.util.Collection;
import java.util.ArrayList;
import java.util.List;


public class MaxTriangle
{
    private Collection<Point> collections;
    
    public Collection<Point> getMaxTriangle(Collection<Point> points){
        if(points == null || points.size() < 3){
            return new ArrayList<>();
            
        }
        
        List<Point> pointList = new ArrayList<>(points);
        
        //
        double maxArea = 0.0;
        Point bestP1 = null;
        Point bestP2 = null;
        Point bestP3 = null;
        
        int n = pointList.size();
        
        for(int i = 0; i < n-2; i++){
            for(int j = i + 1; j < n - 1; j++){
                for(int k = j+1; k < n; k++){
                    Point p1 = pointList.get(i);
                    Point p2 = pointList.get(j);
                    Point p3 = pointList.get(k);
                    
                    if(p1 == null || p2 == null || p3 == null){
                        continue;
                    }
                    
                    //Calculate area
                    double area = calculateArea(p1,p2,p3);
                    
                    if(area > maxArea){
                        maxArea = area;
                        bestP1 = p1;
                        bestP2 = p2;
                        bestP3 = p3;
                    }
                }
            }
        }
        //Build collection
        Collection<Point> result = new ArrayList<>();
        if(bestP1 != null){
            result.add(bestP1);
            result.add(bestP2);
            result.add(bestP3);
        }
        
        return result;
    }
    
    ///Helper method to calculate the area of a triangle
    private double calculateArea(Point p1, Point p2, Point p3){
        double x1 = p1.getX();
        double y1 = p1.getY();
        double x2 = p2.getX();
        double y2 = p2.getY();
        double x3 = p3.getX();
        double y3 = p3.getY();
        
        double area = 0.5 * Math.abs(
            x1 * (y2 - y3) +
            x2 * (y3 - y1) +
            x3 * (y1 - y2)
            );
            
            return area;
    }
}