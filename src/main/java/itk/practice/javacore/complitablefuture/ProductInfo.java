package itk.practice.javacore.complitablefuture;

public record ProductInfo(
        String name,
        double price,
        String description,
        double rating
) {

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "ProductInfo{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", description='" + description + '\'' +
                ", rating=" + rating +
                '}';
    }

    public static class Builder {

        private String name;
        private double price = 0.0;
        private String description = "No data";
        private double rating = 0.0;

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder price(double price) {
            this.price = price;
            return this;
        }

        public Builder description(String description) {
            this.description = description;
            return this;
        }

        public Builder rating(double rating) {
            this.rating = rating;
            return this;
        }

        public ProductInfo build() {
            if (name == null || name.isBlank()) {
                throw new IllegalStateException("Product name must be set");
            }
            if (price < 0) {
                throw new IllegalArgumentException("Price must not be negative: " + price);
            }
            if (rating < 0 || rating > 5) {
                throw new IllegalArgumentException("Rating must be between 0 and 5: " + rating);
            }
            return new ProductInfo(name, price, description, rating);
        }
    }
}