import java.util.Date; 
public class GeometryObject {
    private String color; 
    private boolean filled; 
    private Date dateCreated;
    

    public GeometryObject(){
        color = "white"; 
        filled = false; 
    }

    public GeometryObject(String color, boolean filled){ 
       this.color = color; 
       this.filled = filled;
    }
    
    public String getColor() {
        return color;
    }
    public boolean isFilled() {
        return filled;
    }
    public Date getDateCreated() {
        return dateCreated;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public void setDateCreated(Date dateCreated) {
        this.dateCreated = dateCreated;
    }

    @Override
    public String toString() {
        return "GeometryObject [color=" + color + ", filled=" + filled + ", dateCreated=" + dateCreated + "]";
    }
    

}
