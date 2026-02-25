public class Triangle {
    private double slide1; 
    private double slide2; 
    private double slide3; 

    Triangle() { 
        slide1 = 0; 
        slide2 = 0; 
        slide3 = 0; 
        }
    Triangle(double slide1, double slide2, double slide3){ 
        this.slide1 = slide1; 
        this.slide2 = slide2; 
        this.slide3 = slide3; 
    }

    public double getSlide1(double slide1){ 
        return slide1; 
    }
    public double getSlide2(double slide2){
    return slide2; 
    }
    public double getSlide3 (double slide3){
    return slide3; 
    }
    @Override
    public String toString() {
        return "Triangle [slide1=" + slide1 + ", slide2=" + slide2 + ", slide3=" + slide3 + "]";
    }
    



}
