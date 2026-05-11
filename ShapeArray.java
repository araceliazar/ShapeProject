public class ShapeArray {

    public static void main(String[] args) {

        Shape sphere = new Sphere(5);
        Shape cylinder = new Cylinder(4, 7);
        Shape cone = new Cone(3, 6);

        Shape[] shapeArray = {sphere, cylinder, cone};

        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
            System.out.println();
        }
    }
}
