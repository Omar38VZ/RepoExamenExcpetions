public class Circle {
    private double radius; 
    Circle () { 
        radius = 0; 
    }

    Circle (double radius) { 
        this.radius = radius; 
    }

    public double getRadius() {
        return radius;
    }
    
    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea(double area){ 
        return area; 
    }
    
    public double getPerimeter(double perimeter) {
        return perimeter;
    }
    public double getDiameter(double diameter) { 
        return diameter; 
    }
    
    public void printCircle() { 
        System.out.println("Circulo");
    }
}
