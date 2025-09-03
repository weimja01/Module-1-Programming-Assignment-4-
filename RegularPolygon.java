/*Jeff Weimer
 * Module 1 Programming Assignment (4) 
 * 9/2/25
 */
public class RegularPolygon {
    private int n = 3; // number of sides in polygon
    private double side = 1; // length of side
    private double x = 0; // x coordinate
    private double y = 0; // y coordinate

    public RegularPolygon(){
    }

    public RegularPolygon(int n, double side){
        this.n = n;
        this.side = side;
    }
   
    public RegularPolygon(int n, double side, double x, double y){
        this.n = n;
        this.side = side;
        this.x = x;
        this.y = y;
    }

    public int getN() {
        return n;
    }
    public void setN(int n) {
        this.n = n;
    }
    public double getSide() {
        return side;
    }
    public void setSide(double side) {
        this.side = side;
    }
    public double getX() {
        return x;
    }
    public void setX(double x) {
        this.x = x;
    }
    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }

    public double getPerimeter(){
       return n * side;
    }
    public double getArea(){
        return (n * Math.pow(side, 2)) / (4 * Math.tan(Math.PI/n));
       
    }
    
public static void main(String[] args){
    RegularPolygon polygon1 = new RegularPolygon();
    RegularPolygon polygon2 = new RegularPolygon(6, 4);
    RegularPolygon polygon3 = new RegularPolygon(10, 4, 5.6, 7.8);

    System.out.println("Polygon 1 - Perimeter: " + polygon1.getPerimeter() + 
                       ", Area: " + polygon1.getArea());
    System.out.println("Polygon 2 - Perimeter: " + polygon2.getPerimeter() + 
                       ", Area: " + polygon2.getArea());
    System.out.println("Polygon 3 - Perimeter: " + polygon3.getPerimeter() + 
                       ", Area: " + polygon3.getArea());
}


}
