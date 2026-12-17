public class Monster {
    private String name;
    private int health;
    private int attackDamage;
    private boolean isBoss;

    public Monster() {
        this.name = "Goblin Scout";
        this.health = 50;
        this.attackDamage = 10;
        this.isBoss = false;
    }

    public Monster(String name, int health, int attackDamage, boolean isBoss) {
        this.name = name;
        this.health = health;
        this.attackDamage = attackDamage;
        this.isBoss = isBoss;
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

    public int getAttackDamage() {
        return attackDamage;
    }

    public void setAttackDamage(int attackDamage) {
        this.attackDamage = attackDamage;
    }

    public boolean isBoss() {
        return isBoss;
    }

    public void setBoss(boolean isBoss) {
        this.isBoss = isBoss;
    }

    public boolean isStrongerThan(Monster other) {
        if (other == null) {
            return true;
        }
        int thisScore = this.health + (this.attackDamage * 2);
        int otherScore = other.getHealth() + (other.getAttackDamage() * 2);
        return thisScore > otherScore;
    }

    public int calculateAttack() {
        // Boss enters rage state (+10 damage) when below 40 HP
        if (this.isBoss && this.health < 40) {
            System.out.println("[RAGE STATE] " + this.name + " is furious and deals +10 bonus damage!");
            return this.attackDamage + 10;
        }
        return this.attackDamage;
    }

    @Override
    public String toString() {
        String type = isBoss ? "BOSS" : "Regular";
        return name + " [" + type + "] | HP: " + health + " | ATK: " + attackDamage;
    }
}
