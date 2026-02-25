public class Rectangle extends GeometryObject{
    private double width; 
    private double heigth; 
    Rectangle() { 
        width = 0; 
        heigth = 0; 
    } 
    Rectangle(double width, double heigth) {
        this.width = width;
        this.heigth = heigth; 
    }
    Rectangle (double width, double heigth, String color, boolean filled){
        super(color, filled); 
        this.width = width; 
        this.heigth = heigth;
    }

    public double getWidth(){
        return width;
    }
    public double getHeigth() {
        return heigth;
    }
    
    public void setWidth(double width){
        this.width = width;
    }
    public void setHeigth(double heigth) {
        this.heigth = heigth;
    }
    public double getPerimeter(double perimeter) {
         return perimeter;
    }
    
}
