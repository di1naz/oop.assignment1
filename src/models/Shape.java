package models;
import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point.java>)
    private ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point.java) - adds to the container
    public void addPoint(Point p){
        points.add(p);
    }
    // calculatePerimeter()
    public double calculatePerimeter(){
        double sum=0;
        for (int i=0; i< points.size(); i++){
            Point current = points.get(i);
            Point next = points.get((i+1) % points.size());
                    sum+=current.distance(next);
        }
        return sum;
    }
    // getAverageSide()
    public double getAverageSide(){
        return calculatePerimeter()/points.size();
    }

    // getLongestSide()
    public double getLongestSide(){
        double max = 0;
        for (int i=0; i<points.size();i++){
            Point current = points.get(i);
            Point next = points.get((i+1) % points.size());
            double distance = current.distance(next);
            if (distance>max){
                max=distance;
            }
        }
        return max;
    }
}