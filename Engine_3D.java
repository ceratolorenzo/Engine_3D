import javax.swing.*; //Contains window (JFrame) and panel (JPanel) tools
import java.awt.*; //Contains Graphics tool used to draw geometry
import java.lang.Math;

public class Engine_3D extends JPanel {
    //GLOBAL VARIABLES
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;
    public static final int FOCAL_LENGTH = 1000;
    public static final int CAMERA_DISTANCE = 10;
    public static final double SPEED = 1;

    public static double angle = 0;

    private static final Point3D[] vertices = {
        new Point3D(-1, -1, -1), new Point3D(1, -1, -1), new Point3D(1, -1, 1), new Point3D(-1, -1, 1),
        new Point3D(-1,  1, -1), new Point3D(1,  1, -1), new Point3D(1,  1, 1), new Point3D(-1,  1, 1)
    };

    private static final Edge[] edges = {
        new Edge(0, 1), new Edge(1, 2), new Edge(2, 3), new Edge(3, 0), //bottom edges
        new Edge(4, 5), new Edge(5, 6), new Edge(6, 7), new Edge(7, 4), //top edges
        new Edge(0, 4), new Edge(1, 5), new Edge(2, 6), new Edge(3, 7)  //vertical edges
    };

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g); //clear previous frame
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight()); //black background
        g.setColor(Color.WHITE);

        // for (Point3D p : vertices) {
        //     Point3D rotatedPoint = rotateX(p, angle);
        //     drawPoint(g, rotatedPoint);
        // }

        for (Edge e : edges) {
            Point3D p1 = vertices[e.start];
            Point3D p2 = vertices[e.end];

            p1 = rotateX(p1, angle);
            p1 = rotateY(p1, angle);
            p1 = rotateZ(p1, angle);

            p2 = rotateX(p2, angle);
            p2 = rotateY(p2, angle);
            p2 = rotateZ(p2, angle);

            drawLine(g, p1, p2);
        }
    }

    private void drawPoint(Graphics g, Point3D p) {
        int pointSize = 6;
        double x = projectPoint(p.x, p.z) + getWidth() / 2;
        double y = projectPoint(p.y, p.z) + getHeight() / 2;

        g.fillOval((int)x - pointSize / 2, (int)y - pointSize / 2, pointSize, pointSize);
    }

    private void drawLine(Graphics g, Point3D p1, Point3D p2) {
        //project the two points
        double x1 = projectPoint(p1.x, p1.z) + getWidth() / 2;
        double y1 = projectPoint(p1.y, p1.z) + getHeight() / 2;
        double x2 = projectPoint(p2.x, p2.z) + getWidth() / 2;
        double y2 = projectPoint(p2.y, p2.z) + getHeight() / 2;

        //draw line
        g.drawLine((int)x1, (int)y1, (int)x2, (int)y2);
    }

    private double projectPoint(double coord, double z) {
        // Standard projection formula
        return (coord * FOCAL_LENGTH) / (z + CAMERA_DISTANCE);
    }

    //rotation matrices found at: https://i.sstatic.net/W3hip.jpg
    private Point3D rotateX(Point3D p, double rotation) {
        Point3D rotatedPoint = new Point3D();
        rotatedPoint.x = p.x;
        rotatedPoint.y = Math.cos(rotation) * p.y - Math.sin(rotation) * p.z;
        rotatedPoint.z = Math.sin(rotation) * p.y + Math.cos(rotation) * p.z;
        return rotatedPoint;
    }

    private Point3D rotateY(Point3D p, double rotation) {
        Point3D rotatedPoint = new Point3D();
        rotatedPoint.x = Math.cos(rotation) * p.x + Math.sin(rotation) * p.z;
        rotatedPoint.y = p.y;
        rotatedPoint.z = -Math.sin(rotation) * p.x + Math.cos(rotation) * p.z;
        return rotatedPoint;
    }

    private Point3D rotateZ(Point3D p, double rotation) {
        Point3D rotatedPoint = new Point3D();
        rotatedPoint.x = Math.cos(rotation) * p.x - Math.sin(rotation) * p.y;
        rotatedPoint.y = Math.sin(rotation) * p.x + Math.cos(rotation) * p.y;
        rotatedPoint.z = p.z;
        return rotatedPoint;
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("3D Engine");

        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Engine_3D engine = new Engine_3D();

        frame.add(engine);
        frame.setVisible(true);

        while (true) {
            angle += 0.01*SPEED;
            if (angle == 2*Math.PI) { angle = 0; }

            engine.repaint();

            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}