package app.entities;
import jakarta.persistence.*;
@Entity
@Table(name = "publications")
public class PublicationEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    private String productId; private String title; private double price; private int copies;
    public PublicationEntity() {}
    public PublicationEntity(String productId, String title, double price, int copies) {
        this.productId = productId; this.title = title; this.price = price; this.copies = copies;
    }
    public Long getId() { return id; } void setId(Long id) { this.id = id; }
    public String getProductId() { return productId; } void setProductId(String pId) { this.productId = pId; }
    public String getTitle() { return title; } void setTitle(String t) { this.title = t; }
    public double getPrice() { return price; } void setPrice(double p) { this.price = p; }
    public int getCopies() { return copies; } void setCopies(int c) { this.copies = c; }
}
