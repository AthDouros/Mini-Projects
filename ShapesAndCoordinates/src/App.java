import java.util.ArrayList;

public class App {
    public static void main(String[] args) throws Exception {
        Polygon tri = new Polygon();
        
        Point p0 = new Point();
        tri.addPoint(0, p0);

        Point p1 = new Point(1.0, 0.0);
        tri.addPoint(1, p1);

        tri.addPoint(2, new Point(0.0, 1.0));

        System.out.println(tri);
        System.out.println("Perimeter: " + tri.perimeter());
    }
}
