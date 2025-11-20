package projekat4;

public class Player extends GameObject {
    private String name;
    private int health;

    public Player(String name, int x, int y, Collidable collider, int health) {
        super(x, y, collider);
        setName(name);
        setHealth(health);
    }

    public void setName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name cannot be null");
        }

        name = name.trim().replaceAll(" +", " ");
        if (name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        // Capitalize each word
        String[] parts = name.split(" ");
        StringBuilder fixed = new StringBuilder();
        for (String p : parts) {
            fixed.append(p.substring(0, 1).toUpperCase())
                 .append(p.substring(1).toLowerCase())
                 .append(" ");
        }
        this.name = fixed.toString().trim();
    }

    public void setHealth(int health) {
        if (health < 0 || health > 100) {
            throw new IllegalArgumentException("Health must be between 0 and 100");
        }
        this.health = health;
    }

    @Override
    public String getDisplayName() {
        return name;
    }

    @Override
    public String toString() {
        return "Player: " + name + " (health = " + health + ")";
    }
}


