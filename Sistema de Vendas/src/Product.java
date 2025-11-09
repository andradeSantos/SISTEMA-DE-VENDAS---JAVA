public class Product {
    private Integer productID;
    private String productName;
    private Double productPrice;
    private Integer productQuantity;
    private static int newProductID = 1;

    public Product() {
        this.productID = productID;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public Integer getProductID() {
        return productID;
    }

    public void setProductID() {
        this.productID = newProductID++;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Double getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(Double productPrice) {
        this.productPrice = productPrice;
    }

    public Integer getProductQuantity() {
        return productQuantity;
    }

    public void setProductQuantity(Integer productQuantity) {
        this.productQuantity = productQuantity;
    }

    public void setProduct(String productName, double productPrice, int productQuantity) {
        setProductID();
        setProductName(productName);
        setProductPrice(productPrice);
        setProductQuantity(productQuantity);
    }
}
