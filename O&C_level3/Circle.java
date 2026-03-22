class Circle {
    double radius;

    
    Circle() {
            this(5);
    }

    
    Circle(double r) {
        this(5);   
        radius = r;
    }

    void display() {
        double area = Math.PI * radius * radius;
        System.out.println("Radius: " + radius);
        System.out.println("Area: " + area);
    }

    public static void main(String[] args) {
        Circle c1 = new Circle();
        Circle c2 = new Circle(10);

        c1.display();
        c2.display();
    }
}