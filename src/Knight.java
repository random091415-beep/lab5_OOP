public class Knight implements Warrior{

    private String name;
    private int hp;
    private int atk;
    private int def;
    private int magic;
    private int speed;
    private int level;
    private boolean guarding = false;

    public Knight(String name) {

        this.name = name;

        this.hp = 150;
        this.atk = 25;
        this.def = 15;
        this.magic = 5;
        this.speed = 10;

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
     * Deals lightning damage and reduces target defense.
     *
     * Preconditions:
     * - target != null
     * - Warrior is alive
     **
     * Postconditions:
     * - Target takes damage
     * - Target defense decreases
     *
     * Side Effects:
     * - Target HP and Defense change
     */
    @Override
    public void lightningStrike(RPGCharacter target) {

        target.DMG_Receive(atk + 15);
        target.modifyDefense(-2);
    }
    /**
     * Increases Warrior speed and defense.
     *
     * Pr*conditions:
     * - Warrior is alive
     **
     * Postconditions:
     * - Speed increases
     * - Defense increases
     *
     * Side Effects:
     * - Speed and Defense values change
     */
    @Override
    public void quickReflexes() {

        speed += 5;
        def += 5;
    }
    /**
     * Performs a powerful light attack.
     *
     * Preconditions:
     * - target != null
     * - Warrior is alive
     *
     * Postconditions:
     * - Target receives heavy damage
     *
     * Side Effects:
     * - Target HP changes
     */
    @Override
    public void cleavingLight(RPGCharacter target) {

        target.DMG_Receive(atk * 2);
    }
}
