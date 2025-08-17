public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5.0);

        double area = Circle.area(circle.getRadius());
        double circumference = Circle.circumference(circle.getRadius());

        System.out.println("Аянты: " + area);
        System.out.println("Чиймеси: " + circumference);

    }
}