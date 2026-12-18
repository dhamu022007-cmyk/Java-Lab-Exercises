package generics;
class ArraySumClass {
    
    <T extends Number> double sum(T[] a) {
        double total = 0;

        for (int i = 0; i < a.length; i++) {
            total = total + a[i].doubleValue();
        }

        return total;
    }
}

public class ArraySum {
    public static void main(String[] args) {

        ArraySumClass obj = new ArraySumClass();

        Integer[] a1 = {10, 20, 30};
        Float[] a2 = {10.5f, 20.5f, 30.0f};
        Double[] a3 = {10.5, 20.5, 30.0};

        System.out.println("Integer Sum = " + obj.sum(a1));
        System.out.println("Float Sum = " + obj.sum(a2));
        System.out.println("Double Sum = " + obj.sum(a3));
    }
}
