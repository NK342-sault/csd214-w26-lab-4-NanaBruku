package csd214.bookstore.entities;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("RPG_GAME")
public class RPGgameEntity extends VideoGameEntity {

    @Column(name = "main_story_hours")
    private int mainStoryHours;

    public RPGgameEntity() {
        super();
    }

    public RPGgameEntity(String name, String platform, double price, int mainStoryHours) {
        super(name, platform, price);
        this.mainStoryHours = mainStoryHours;
    }

    public int getMainStoryHours() { return mainStoryHours; }
    public void setMainStoryHours(int mainStoryHours) { this.mainStoryHours = mainStoryHours; }
}
