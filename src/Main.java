import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== OVERFOLK ===");
        System.out.print("Enter your hero's name: ");
        String rawName = scanner.nextLine();

        // String Methods 1 & 2: trim() and toUpperCase()
        String cleanName = rawName.trim();
        if (cleanName.length() == 0) { // String Method 3: length()
            cleanName = "VALIANT KNIGHT";
        } else {
            cleanName = cleanName.toUpperCase() + " THE BRAVE";
        }

        // Create hero using overloaded constructor
        Player hero = new Player(cleanName, 120, 25);
        System.out.println("\nWelcome, " + hero.getName() + "!");
        // Demonstrating static variable from Player class
        System.out.println("Total Heroes Registered in Realm: " + Player.totalPlayersCreated);
        System.out.println(hero.toString());

        // Populate array of Monster objects (Mix of default and overloaded constructors)
        Monster[] dungeonRoster = {
                new Monster(),
                new Monster("Shadow Wolf", 65, 14, false),
                new Monster("Obsidian Golem", 110, 18, true),
                new Monster("Inferno Dragon", 140, 22, true)
        };

        // Difficulty selection (User input passed to brain method)
        System.out.print("\nDo you want to fight a BOSS monster? (yes/no): ");
        String diffChoice = scanner.nextLine().trim();
        // String Method 4: equalsIgnoreCase()
        boolean fightBoss = diffChoice.equalsIgnoreCase("yes");

        // Brain method call (Loop 1 is inside selectStrongestMonster)
        Monster enemy = hero.selectStrongestMonster(dungeonRoster, fightBoss);

        System.out.println("\nA wild challenger approaches!");
        System.out.println(enemy.toString());

        // Turn-Based Combat Loop (Loop 2: while loop)
        while (hero.getHealth() > 0 && enemy.getHealth() > 0) {
            System.out.println("\n----------------------------------------");
            System.out.println(hero.toString());
            System.out.println(enemy.toString());
            System.out.print("Choose an action [attack / heal / inspect]: ");
            String action = scanner.nextLine().trim();

            // if-else if-else chain (Rubric: If-else statement AND if-else if)
            if (action.equalsIgnoreCase("attack")) {
                int dmg = hero.getAttackPower();
                enemy.setHealth(enemy.getHealth() - dmg);
                System.out.println("You strike " + enemy.getName() + " for " + dmg + " damage!");
            } else if (action.equalsIgnoreCase("heal")) {
                hero.heal();
            } else if (action.equalsIgnoreCase("inspect")) {
                System.out.println("Inspecting Target -> " + enemy.toString());
                if (enemy.isBoss()) {
                    System.out.println("Warning: Bosses enter RAGE STATE below 40 HP!");
                }
                continue; // Inspecting does not waste your turn
            } else {
                System.out.println("Invalid command! You hesitated and lost your turn.");
            }

            // Enemy's turn if still alive
            if (enemy.getHealth() > 0) {
                int enemyDmg = enemy.calculateAttack();
                hero.setHealth(hero.getHealth() - enemyDmg);
                System.out.println(enemy.getName() + " attacks you for " + enemyDmg + " damage!");
            }
        }

        // End of battle result
        System.out.println("\n========================================");
        if (hero.getHealth() > 0) {
            System.out.println("VICTORY! " + hero.getName() + " defeated " + enemy.getName() + "!");
        } else {
            System.out.println("DEFEAT! " + hero.getName() + " has fallen in battle...");
        }

        scanner.close();
    }
}
