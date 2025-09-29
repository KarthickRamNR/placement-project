Structural Pattern – Decorator Pattern

Use Case: Adding extra features to an online course (Basic Course → Certificate → Doubt Clearing).

// Component
interface Course {
    String getDescription();
    int getCost();
}

// Concrete Component
class BasicCourse implements Course {
    @Override
    public String getDescription() { return "Basic Course"; }
    @Override
    public int getCost() { return 1000; }
}

// Decorator
abstract class CourseDecorator implements Course {
    protected Course decoratedCourse;
    public CourseDecorator(Course c) { this.decoratedCourse = c; }
}

// Concrete Decorators
class CertificateDecorator extends CourseDecorator {
    public CertificateDecorator(Course c) { super(c); }
    @Override
    public String getDescription() { return decoratedCourse.getDescription() + " + Certificate"; }
    @Override
    public int getCost() { return decoratedCourse.getCost() + 500; }
}

class DoubtClearingDecorator extends CourseDecorator {
    public DoubtClearingDecorator(Course c) { super(c); }
    @Override
    public String getDescription() { return decoratedCourse.getDescription() + " + Doubt Clearing"; }
    @Override
    public int getCost() { return decoratedCourse.getCost() + 300; }
}

public class DecoratorDemo {
    public static void main(String[] args) {
        Course course = new BasicCourse();
        course = new CertificateDecorator(course);
        course = new DoubtClearingDecorator(course);

        System.out.println("Course Details: " + course.getDescription());
        System.out.println("Total Cost: " + course.getCost());
    }
}

