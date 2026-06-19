public class ShapeDemo {

    public static void printAreas(Shape[] shapes) {

        for (Shape s : shapes) {

            System.out.println(
                    s +
                    " Area = "
                    + s.getArea());
        }

    }

    public static Shape largest(Shape[] shapes) {

        Shape largest = shapes[0];

        for (int i = 1; i < shapes.length; i++) {

            if (shapes[i].getArea() >
                    largest.getArea()) {

                largest = shapes[i];
            }

        }

        return largest;
    }

    public static void main(String[] args) {

        try {

            Shape s1 =
                    new Circle(7, "Red", true);

            Shape s2 =
                    new Rectangle(5, 4,
                            "Blue", true);

            Shape s3 =
                    new Triangle(3, 4, 5,
                            "Green", false);

            Shape[] shapes =
                    {s1, s2, s3};

            System.out.println("Areas");

            printAreas(shapes);

            System.out.println();

            System.out.println(
                    "Largest Shape:");

            System.out.println(
                    largest(shapes));

            // Invalid triangle
            Triangle t =
                    new Triangle(
                            2,
                            3,
                            8,
                            "Yellow",
                            true);

        } catch (InvalidShapeException e) {

            System.out.println(
                    "Exception caught: "
                    + e.getMessage());

        }

    }

}