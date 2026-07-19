public class Player extends Character {
    int lives;
    
    public Player(String name){
        super(name);
        this.maxHealth = 100;
        this.health = maxHealth;
        this.strength = 15;
        this.potionLevel = 100;
        this.lives = 3;
    }
}
