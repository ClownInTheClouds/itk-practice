package itk.practice.javacore.complitablefuture;

public class Main {

    private static final String PRODUCT_NAME = "Laptop";

    public static void main(String[] args) {
        DataAggregator aggregator = new DataAggregator();

        System.out.println("=== Starting data collection for product: " + PRODUCT_NAME + " ===");
        ProductInfo info = aggregator.aggregateProductInfo(PRODUCT_NAME);
        System.out.println("Result: " + info);

        for (int run = 2; run <= 4; run++) {
            System.out.println("\n=== Attempt " + run + " ===");
            ProductInfo productInfo = aggregator.aggregateProductInfo(PRODUCT_NAME);
            System.out.println("Result: " + productInfo);
        }
    }
}