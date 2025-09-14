public class TemplateMethods {
    
    public static <T extends Comparable<T>> T maxOfThree(T a, T b, T c) {
        T max = a;
        if (b.compareTo(max) > 0) {
            max = b;
        }
        if (c.compareTo(max) > 0) {
            max = c;
        }
        return max;
    }
    
    public static <T extends Comparable<T>> T minOfFive(T a, T b, T c, T d, T e) {
        T min = a;
        if (b.compareTo(min) < 0) min = b;
        if (c.compareTo(min) < 0) min = c;
        if (d.compareTo(min) < 0) min = d;
        if (e.compareTo(min) < 0) min = e;
        return min;
    }
    
    public static <T extends Number> double average(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Массив не может быть пустым");
        }
        
        double sum = 0.0;
        for (T element : array) {
            sum += element.doubleValue();
        }
        return sum / array.length;
    }
    
    public static <T extends Comparable<T>> T arrayMax(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Массив не может быть пустым");
        }
        
        T max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(max) > 0) {
                max = array[i];
            }
        }
        return max;
    }
    
    public static <T extends Comparable<T>> T arrayMin(T[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Массив не может быть пустым");
        }
        
        T min = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i].compareTo(min) < 0) {
                min = array[i];
            }
        }
        return min;
    }
    
    public static <T extends Comparable<T>> void bubbleSort(T[] array) {
        if (array == null || array.length <= 1) {
            return;
        }
        
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (array[j].compareTo(array[j + 1]) > 0) {
                    // Меняем элементы местами
                    T temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
    
    public static <T> void printArray(T[] array) {
        for (T element : array) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        System.out.println("Максимум из 3, 7, 5: " + maxOfThree(3, 7, 5));
        System.out.println("Максимум из 3.5, 2.1, 4.8: " + maxOfThree(3.5, 2.1, 4.8));
        System.out.println("Максимум из 'a', 'z', 'm': " + maxOfThree('a', 'z', 'm'));
        
        System.out.println("\nМинимум из 10, 5, 8, 3, 7: " + minOfFive(10, 5, 8, 3, 7));
        
        Integer[] intArray = {5, 2, 8, 1, 9, 3};
        Double[] doubleArray = {3.5, 1.2, 4.8, 2.1, 5.6};
        String[] stringArray = {"banana", "apple", "cherry", "date"};
        
        System.out.println("\nИсходный массив целых чисел:");
        printArray(intArray);
        System.out.println("Среднее: " + average(intArray));
        System.out.println("Максимум: " + arrayMax(intArray));
        System.out.println("Минимум: " + arrayMin(intArray));
        
        System.out.println("\nМассив после сортировки:");
        bubbleSort(intArray);
        printArray(intArray);
        
        System.out.println("\nМассив строк:");
        printArray(stringArray);
        System.out.println("Максимум: " + arrayMax(stringArray));
        System.out.println("Минимум: " + arrayMin(stringArray));
        bubbleSort(stringArray);
        System.out.println("После сортировки:");
        printArray(stringArray);
    }
}