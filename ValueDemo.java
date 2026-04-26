value class Point {
    private final double x, y;
    
    public Point(double x, double y) { 
        this.x = x; 
        this.y = y; 
    }
    
    public double x() { return x; }
    public double y() { return y; }
}

public class ValueDemo {
    public static void main(String[] args) {
        Point p = new Point(1.0, 2.0);
        System.out.println("x = " + p.x() + ", y = " + p.y());
    }
}