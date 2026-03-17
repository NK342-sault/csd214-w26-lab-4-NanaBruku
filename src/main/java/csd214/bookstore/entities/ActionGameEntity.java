package csd214.bookstore.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("ACTION_GAME")
public class ActionGameEntity extends VideoGameEntity {

    @Column(name = "is_multiplayer")
    private boolean isMultiplayer;

    public ActionGameEntity() {
        super();
    }

    public ActionGameEntity(String name, String platform, double price, boolean isMultiplayer) {
        super(name, platform, price);
        this.isMultiplayer = isMultiplayer;
    }

    public boolean isMultiplayer() { return isMultiplayer; }
    public void setMultiplayer(boolean multiplayer) { isMultiplayer = multiplayer; }
}