package projekat4;

public class Enemy extends GameObject implements Attacker {

	protected String type;
    protected int damage;
    protected int health;

    public Enemy(String type, int x, int y, Collidable collider, int damage, int health) {
        super(x, y, collider);
        setType(type);
        setDamage(damage);
        setHealth(health);
    }

    public void setType(String type) {
        if (type == null) throw new IllegalArgumentException("Type cannot be null!");

        type = type.trim();
        if (type.isEmpty()) {
            throw new IllegalArgumentException("Type cannot be empty!");
        }

        this.type = type;
    }

    public String getType() { return type; }

    public void setDamage(int d) {
        if (d < 0 || d > 100)
            throw new IllegalArgumentException("Damage must be 0–100!");
        this.damage = d;
    }

    public void setHealth(int h) {
        if (h < 0 || h > 100)
            throw new IllegalArgumentException("Health must be 0–100!");
        this.health = h;
    }

  
    public int getEffectiveDamage() {
        return damage;
    }

   
    public String getDisplayName() {
        return type;
    }

   
    public String toString() {
        return "Enemy[" + type + "] @ (" + getX() + "," + getY() +
               ") DMG=" + damage + " HP=" + health;
    }
}


