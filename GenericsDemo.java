import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

// 1. Generic Class with Type Parameters
class Box<T> {
    private T item;

    public void setItem(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}

// 2. Generic Class with Bounded Type Parameters
// Restricts the type T to be a subclass of Number
class NumericBox<T extends Number> {
    private T num;

    public NumericBox(T num) {
        this.num = num;
    }

    public double getDoubleValue() {
        return num.doubleValue();
    }
}

public class GenericsDemo {

    // 3. Generic Method
    // Can be called with any object type
    public static <E> void printArray(E[] elements) {
        for (E element : elements) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    // 4. Wildcards
    // Unbounded wildcard (?), can accept a List of any type
    public static void printList(List<?> list) {
        for (Object elem : list) {
            System.out.print(elem + " ");
        }
        System.out.println();
    }

    // Upper Bounded Wildcard (? extends Number)
    // Accepts a List of Number or its subclasses (Integer, Double, etc.)
    public static double sumOfList(List<? extends Number> list) {
        double sum = 0.0;
        for (Number num : list) {
            sum += num.doubleValue();
        }
        return sum;
    }

    // Lower Bounded Wildcard (? super Integer)
    // Accepts a List of Integer or its superclasses (Number, Object)
    public static void addIntegers(List<? super Integer> list) {
        list.add(50);
    }

    public static void main(String[] args) {
        System.out.println("--- Generic Classes ---");
        Box<String> stringBox = new Box<>();
        stringBox.setItem("Hello Generics");
        System.out.println("String Box: " + stringBox.getItem());

        Box<Integer> intBox = new Box<>();
        intBox.setItem(100);
        System.out.println("Integer Box: " + intBox.getItem());

        System.out.println("\n--- Bounded Type Parameters ---");
        NumericBox<Double> doubleBox = new NumericBox<>(10.5);
        System.out.println("Numeric Box Double value: " + doubleBox.getDoubleValue());
        // NumericBox<String> errBox = new NumericBox<>("Error"); // This will not compile

        System.out.println("\n--- Generic Methods ---");
        Integer[] intArray = {1, 2, 3, 4, 5};
        String[] stringArray = {"A", "B", "C"};
        System.out.print("Integer Array: ");
        printArray(intArray);
        System.out.print("String Array: ");
        printArray(stringArray);

        System.out.println("\n--- Wildcards ---");
        List<Integer> intList = new ArrayList<>(Arrays.asList(10, 20, 30));
        System.out.print("Print List (Unbounded ?): ");
        printList(intList);
        
        System.out.println("Sum of List (Upper Bounded ? extends Number): " + sumOfList(intList));
        
        System.out.println("Adding 50 using Lower Bounded ? super Integer...");
        addIntegers(intList);
        System.out.print("Updated List: ");
        printList(intList);
    }
}
