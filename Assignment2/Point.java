package Assignment2;

public class Point {
	// Base class
	
	    protected int x;
	    protected int y;

	    // Default constructor
	    public Point() {
	        this.x = 0;
	        this.y = 0;
	    }

	    // Parameterized constructor
	    public Point(int x, int y) {
	        this.x = x;
	        this.y = y;
	    }

	    // Display method
	    public void display() {
	        System.out.println("Point: (x=" + x + ", y=" + y + ")");
	    }
	}

	// Subclass with color
	class ColorPoint extends Point {
	    private String color;

	    // Default constructor
	    public ColorPoint() {
	        super();
	        this.color = "black";
	    }

	    // Parameterized constructor
	    public ColorPoint(int x, int y, String color) {
	        super(x, y);
	        this.color = color;
	    }

	    // Override display method
	    @Override
	    public void display() {
	        System.out.println("ColorPoint: (x=" + x + ", y=" + y + ", color=" + color + ")");
	    }
	}

	// Subclass with z-coordinate
	class Point3D extends Point {
	    private int z;

	    // Default constructor
	    public Point3D() {
	        super();
	        this.z = 0;
	    }

	    // Parameterized constructor
	    public Point3D(int x, int y, int z) {
	        super(x, y);
	        this.z = z;
	    }

	    // Override display method
	    @Override
	    public void display() {
	        System.out.println("Point3D: (x=" + x + ", y=" + y + ", z=" + z + ")");
	    }
	

	// Main class to test
	
	    public static void main(String[] args) {
	        // Base Points
	        Point p1 = new Point();
	        Point p2 = new Point(10, 20);

	        // Color Points
	        ColorPoint cp1 = new ColorPoint();
	        ColorPoint cp2 = new ColorPoint(5, 15, "red");

	        // 3D Points
	        Point3D p3d1 = new Point3D();
	        Point3D p3d2 = new Point3D(1, 2, 3);

	        // Displaying all
	        p1.display();
	        p2.display();
	        cp1.display();
	        cp2.display();
	        p3d1.display();
	        p3d2.display();
	    }
	}


