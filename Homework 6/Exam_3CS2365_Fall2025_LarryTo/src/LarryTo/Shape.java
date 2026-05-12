package LarryTo;// Design an abstract class named shape with the following specifications:
// A field named shape of type String.
// One method, named setShape, that takes a String input.
// One public abstract method named getShape that returns the shape name

public abstract class Shape {
    // Field named shape of type String
    protected String shape;

    // Method to set the shape name
    public void setShape(String shape) {
        this.shape = shape;
    }

    // Public abstract method that returns the shape name
    public abstract String getShape();
}
