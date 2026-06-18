import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;

public class DataAggregator {

    private double fetchPrice() {
        sleep(1000, 3000);
        if (Math.random() < 0.2) throw new RuntimeException("Ошибка цены");
        return Math.round((500 + Math.random() * 1500) * 100.0) / 100.0;
    }

    private String fetchDescription() {
        sleep(1000, 3000);
        if (Math.random() < 0.2) throw new RuntimeException("Ошибка описания");
        String[] desc = {"Описание 1", "Описание 2", "Описание 3"};
        return desc[(int)(Math.random() * desc.length)];
    }

    private double fetchRating() {
        sleep(1000, 3000);
        if (Math.random() < 0.2) throw new RuntimeException("Ошибка рейтинга");
        return Math.round((1 + Math.random() * 4) * 10.0) / 10.0;
    }

    private void sleep(int min, int max) {
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(min, max + 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public ProductInfo aggregateProductInfo(String productName) {
        CompletableFuture<Double> priceFuture = CompletableFuture
                .supplyAsync(this::fetchPrice)
                .exceptionally(ex ->  0.0);

        CompletableFuture<String> descFuture = CompletableFuture
                .supplyAsync(this::fetchDescription)
                .exceptionally(ex ->  "Нет данных");

        CompletableFuture<Double> ratingFuture = CompletableFuture
                .supplyAsync(this::fetchRating)
                .exceptionally(ex -> 0.0);

        CompletableFuture<Void> allFutures = CompletableFuture.allOf(
                priceFuture, descFuture, ratingFuture
        );

        CompletableFuture<ProductInfo> resultFuture = allFutures.thenApply(v -> {
            return new ProductInfo(
                    productName,
                    priceFuture.join(),
                    descFuture.join(),
                    ratingFuture.join()
            );
        });

        return resultFuture.join();
    }
}
