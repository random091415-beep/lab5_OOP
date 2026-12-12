public class Wizard implements Mage {

    private String name;
    private int hp;
    private int atk;
    private int def;
    private int magic;
    private int speed;
    private int level;
    private boolean guarding = false;

    public Wizard(String name) {

        this.name = name;

        this.hp = 100;
        this.atk = 10;
        this.def = 5;
        this.magic = 30;
        this.speed = 15;

        this.level = 1;
    }

    @Override
    public String cname() {
        return name;
    }

    @Override
    public int currentHP() {
        return hp;
    }

    @Override
    public int currentAttack() {
        return atk;
    }

    @Override
    public int currentDefense() {
        return def;
    }

    @Override
    public int currentMagic() {
        return magic;
    }

    @Override
    public int currentSpeed() {
        return speed;
    }

    @Override
    public int currentLevel() {
        return level;
    }

    @Override
    public void attack(RPGCharacter target) {

        int dmg = atk - target.currentDefense();

        if (dmg < 1)
            dmg = 1;

        target.DMG_Receive(dmg);
    }

    @Override
    public void DMG_Receive(int damage) {

        if (guarding)
            damage /= 2;

        hp -= damage;

        if (hp < 0)
            hp = 0;
    }

    @Override
    public void levelUp() {

        level++;

        hp += 20;
        atk += 5;
        def += 3;
        magic += 3;
        speed += 2;
    }

    @Override
    public boolean isAlive() {
        return hp > 0;
    }

    @Override
    public void guard() {
        guarding = true;
    }

    @Override
    public void modifyAttack(int amount) {
        atk += amount;
    }

    @Override
    public void modifyDefense(int amount) {
        def += amount;
    }

    @Override
    public void modifyMagic(int amount) {
        magic += amount;
    }

    @Override
    public void modifySpeed(int amount) {
        speed += amount;
    }

    @Override
    public void status() {

        System.out.println("\n" + name);

        System.out.println("HP : " + hp);
        System.out.println("ATK : " + atk);
        System.out.println("DEF : " + def);
        System.out.println("MAG : " + magic);
        System.out.println("SPD : " + speed);
        System.out.println("LV : " + level);
    }

    @Override
    public void equip(Accessory a) {

        hp += a.getHPBonus();
        atk += a.getAttackBonus();
        def += a.getDefenseBonus();
        magic += a.getMagicBonus();
        speed += a.getSpeedBonus();
    }

    @Override
    public void unequip(Accessory a) {

        hp -= a.getHPBonus();
        atk -= a.getAttackBonus();
        def -= a.getDefenseBonus();
        magic -= a.getMagicBonus();
        speed -= a.getSpeedBonus();
    }
    /**
     * Deals magic damage and reduces target attack.
     *
     ** Preconditions:
     * - target != null
     * - Mage is alive
     *
     * Postconditions:
     * - Target receives damage
     * - Target attack decreases
     *
     * Side Effects:
     * - Target HP and Attack change
     */
    @Override
    public void vollzanbel(RPGCharacter target) {

        target.DMG_Receive(magic + 10);
        target.modifyAttack(-2);
    }
    /**
     * Deals magic damage and reduces target speed.
     *
     * Preconditions:
     * - target != null
     * - Mage is alive
     *
     * Postconditions:
     * - Target receives damage
     * - Target speed decreases
     *
     * Side Effects:
     * - Target HP and Speed change
     */
    @Override
    public void judrajim(RPGCharacter target) {

        target.DMG_Receive(magic + 5);
        target.modifySpeed(-3);
    }
    /**
     * Deals magic damage to target.
     *
     * Preconditions:
     * - target != null
     * - Mage is alive
     *
     * Postconditions:
     * - Target receives magic damage
     *
     * Side Effects:
     * - Target HP changes
     */
    @Override
    public void zoltrakk(RPGCharacter target) {

        target.DMG_Receive(magic * 2);
    }
    /**
     * Creates a magical barrier.
     *
     * Preconditions:
     * - Mage is alive
     *
     * Postconditions:
     * - Defense increases
     *
     * Side Effects:
     * - Defense value changes
     */
    @Override
    public void magicBarrier() {

        def += 15;
    }
}
