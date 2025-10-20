public class Main {
    public static void main(String[] args) {
        System.out.println("AUFGABE 2:");
        int[] numbers = {4, 8, 3, 10, 17};
        System.out.println("Minimale Wert:" + ArrayProcessing.Min(numbers));
        System.out.println("Maximale Wert:" + ArrayProcessing.Max(numbers));
        System.out.println("Maximale Summe:" + ArrayProcessing.maximale_Summer(numbers));
        System.out.println("Minimale Summe:" + ArrayProcessing.minimale_Summe(numbers));
    }
}
