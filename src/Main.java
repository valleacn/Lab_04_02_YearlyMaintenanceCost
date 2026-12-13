public class Main {
    public static void main(String[] args) {
        double springCost = 250.00;
        double summerCost = 180.50;
        double fallCost = 300.25;
        double winterCost = 420.00;
        double yearlyCost = 0.0;

        yearlyCost = springCost + summerCost + fallCost + winterCost;

        System.out.printf("Spring maintenance cost: $%.2f%n", springCost);
        System.out.printf("Summer maintenance cost: $%.2f%n", summerCost);
        System.out.printf("Fall maintenance cost: $%.2f%n", fallCost);
        System.out.printf("Winter maintenance cost: $%.2f%n", winterCost);
        System.out.printf("Total yearly maintenance cost: $%.2f%n", yearlyCost);
    }
}