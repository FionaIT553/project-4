package projekat4;

public class Main {

	public static void main(String[] args) {
		 Player p = new Player(
	                "  peTar   petroviC  ",
	                10, 10,
	                new RectangleCollider(10, 10, 32, 32),
	                100
	        );

	        Game game = new Game(p);

	        Enemy gob = new MeleeEnemy(
	                "Goblin",
	                12, 12,
	                new RectangleCollider(12, 12, 16, 16),
	                20,
	                60
	        );

	        game.addEnemy(gob);

	        Enemy parsed = Game.parseEnemy("Goblin King; 10,10; 32x32; 25; boss");
	        game.addEnemy(parsed);

	        System.out.println("Enemies:");
	        System.out.println(gob);
	        System.out.println(parsed);

	        System.out.println("\nEnemies containing 'gob':");
	        for (Enemy e : game.findByType("gob")) {
	            System.out.println(e);
	        }

	        System.out.println("\nPlayer before collision: " + p);

	        game.resolveCollisions();

	        System.out.println("Player after collision: " + p);

	        System.out.println("\nEvent log:");
	        game.printLog();
	    }
	

	}


