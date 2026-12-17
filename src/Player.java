public class Player {
    public static int totalPlayersCreated = 0;

    private String name;
    private int health;
    private int attackPower;
    private int potions;

    public Player() {
        this.name = "Adventurer";
        this.health = 100;
        this.attackPower = 20;
        this.potions = 3;
        totalPlayersCreated++;
    }

    public Player(String name, int health, int attackPower) {
        this.name = name;
        this.health = health;
        this.attackPower = attackPower;
        this.potions = 3;
        totalPlayersCreated++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if (health < 0) {
            this.health = 0;
        } else {
            this.health = health;
        }
    }

    public int getAttackPower() {
        return attackPower;
    }

    public void setAttackPower(int attackPower) {
        this.attackPower = attackPower;
    }

    public int getPotions() {
        return potions;
    }

    public void setPotions(int potions) {
        this.potions = potions;
    }

    public void heal() {
        if (this.potions > 0) {
            this.potions--;
            this.health += 30;
            System.out.println(this.name + " drank a potion and restored 30 HP! (Potions left: " + this.potions + ")");
        } else {
            System.out.println("No potions remaining! Turn wasted!");
        }
    }


    public Monster selectStrongestMonster(Monster[] dungeonRoster, boolean targetBossesOnly) {
        Monster strongest = null;

        for (int i = 0; i < dungeonRoster.length; i++) {
            Monster current = dungeonRoster[i];

            // Skip defeated monsters or filter by boss preference based on user input
            if (current != null && current.getHealth() > 0) {
                if ((targetBossesOnly && current.isBoss()) || (!targetBossesOnly && !current.isBoss())) {
                    if (strongest == null || current.isStrongerThan(strongest)) {
                        strongest = current;
                    }
                }
            }
        }
        return strongest;
    }

    @Override
    public String toString() {
        return "Hero: " + name + " | HP: " + health + " | ATK: " + attackPower + " | Potions: " + potions;
    }
}