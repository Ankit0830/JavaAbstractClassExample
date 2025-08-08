package abstractex;

abstract class Shape
{
    abstract public double perimeter ();
    abstract public double area ();
}

class Circle extends Shape 
{
    double radius;
    public double perimeter()
    {
        return 2*Math.PI*radius;
    }
    public double area()
    {
        return Math.PI*radius*radius;
    }
}

class Rectangle extends Shape
{
    double length;
    double breath;
    
    public double perimeter()
    {
        return 2*(length+breath);
    }
    public double area()
    {
        return length*breath;
    }
}
public class AbstractEx 
{
    public static void main(String[] args) 
    {
        // Circle object
        Circle s = new Circle();
        s.radius = 10.5;

        System.out.println("The Perimeter of Circle: " + s.perimeter());
        System.out.println("The Area of Circle: " + s.area());

        // Using Shape reference
        Shape r = s;
        System.out.println("Accessing Circle Area using Shape reference: " + r.area());

        // Rectangle object
        Rectangle rec = new Rectangle();
        rec.length = 20;
        rec.breath = 10;

        System.out.println("The Perimeter of Rectangle: " + rec.perimeter());
        System.out.println("The Area of Rectangle: " + rec.area());
    }
}

