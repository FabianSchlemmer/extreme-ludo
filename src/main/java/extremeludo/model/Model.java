package extremeludo.model;

public class Model {
    private Point trianglePos = new Point(100, 100);
    private float triangleSize = 30;

    public Model() {
    }

    public void update() {

    }

    public Point[] getTriangle() {
        return new Point[] {
                new Point(trianglePos.getX() - triangleSize/2, trianglePos.getY() - triangleSize/2),
                new Point(trianglePos.getX() + triangleSize/2, trianglePos.getY() - triangleSize/2),
                new Point(trianglePos.getX(), trianglePos.getY() + triangleSize/2)
        };
    }

    public void moveTriangle(Point newCenter) {
        trianglePos = newCenter;
    }
}
