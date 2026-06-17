package org.ictkerala.pack;

public class Inventory {

    private int inventoryId;
    private int productId;
    private int stockQuantity;

    public Inventory(int inventoryId,
                     int productId,
                     int stockQuantity) {

        this.inventoryId = inventoryId;
        this.productId = productId;
        this.stockQuantity = stockQuantity;
    }

    public int getInventoryId() {
        return inventoryId;
    }

    public int getProductId() {
        return productId;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }
}
