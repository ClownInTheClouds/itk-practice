package itk.practice.javacore.complitablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class DataAggregator {

    public ProductInfo aggregateProductInfo(String productName) {
        var priceFuture = fetchAsync("price", MockProductService::randomPrice, 0.0);
        var descriptionFuture = fetchAsync("description", MockProductService::randomDescription, "No data");
        var ratingFuture = fetchAsync("rating", MockProductService::randomRating, 0.0);

        return CompletableFuture.supplyAsync(ProductInfo::builder)
                .thenApply(builder -> builder.name(productName))
                .thenCombine(priceFuture, ProductInfo.Builder::price)
                .thenCombine(descriptionFuture, ProductInfo.Builder::description)
                .thenCombine(ratingFuture, ProductInfo.Builder::rating)
                .thenApply(ProductInfo.Builder::build)
                .join();
    }

    private <T> CompletableFuture<T> fetchAsync(String source, Supplier<T> service, T fallback) {
        return CompletableFuture.supplyAsync(() -> callService(source, service))
                .exceptionally(ex -> {
                    System.out.println("  [fallback] " + source + ": " + ex.getMessage());
                    return fallback;
                });
    }

    private <T> T callService(String source, Supplier<T> service) {
        ServiceSimulator.simulateDelay();
        if (ServiceSimulator.shouldFail()) {
            throw new RuntimeException(source + " service is temporarily unavailable");
        }
        T value = service.get();
        System.out.println("  [ok] " + source + " fetched: " + value);
        return value;
    }
}