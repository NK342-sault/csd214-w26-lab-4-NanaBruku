package csd214.bookstore.entities;

import csd214.bookstore.pojos.VideoGame;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import java.util.Objects;

@Entity
public abstract class VideoGameEntity extends ProductEntity {

    @Column(name = "platform")
    private String platform;

    // No-Arg Constructor
    protected VideoGameEntity() {
        super();
    }

    // Loaded Constructor - Chains up to ProductEntity
    public VideoGameEntity(String name, String platform, double price) {
        super(name, price);
        this.platform = platform;
    }

    public String getPlatform() { return platform; }
    public void setPlatform(String platform) { this.platform = platform; }

    // Identity and Boilerplate (Using productId from parent)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof VideoGame that)) return false;
        return Objects.equals(getProductId(), that.getProductId());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getProductId());
    }

    @Override
    public String toString() {
        return "VideoGame{" +
                "productId='" + getProductId() + '\'' +
                ", name='" + getName() + '\'' +
                ", platform='" + platform + '\'' +
                '}';
    }
}
