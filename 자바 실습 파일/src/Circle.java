public class Circle {
    int radius;
    String name;

    public Circle() {
        radius = 1;
        name = "";
    }

    public double getArea() {
        return 3.14 * radius * radius;
    }
    
    public static void main(String[] args) {
        Circle pizza = new Circle();
        pizza.radius = 10;
        pizza.name = "자바피자";
        double area = pizza.getArea();
        System.out.println(pizza.name + "의 면적은 " + area);
        Circle dounut = new Circle();
        dounut.name = "자바도넛";
        dounut.radius = 2;
        double area2 = dounut.getArea();
        System.out.println(dounut.name + "의 면적은 " + area2);         
    }
}
