import java.util.ArrayList;

public class Polygon {
    private ArrayList<Point> points = new ArrayList<Point>();


    public void addPoint(int pos, Point pt) {

        points.add(new Point(pt.getX(), pt.getY()));
    }

    public double perimeter() {
        double sum = 0.0;

        for (int i = 0; i < points.size()-1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i+1);
            sum += p1.distTo(p2);
        }

        Point p1 = points.get( points.size()-1);
        Point p2 = points.get(0);
        sum += p1.distTo(p2);

        return sum;
    }

    public String toString() {
        String result = points.get(0).toString(); 

        for (int i = 1; i <  points.size(); i++) {
            result = result + " -- " + points.get(i);
        }

        return result;
    }
}
