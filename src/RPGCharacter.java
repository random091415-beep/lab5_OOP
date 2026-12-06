public interface RPGCharacter {

    String cname();

    int currentHP();
    int currentAttack();
    int currentDefense();
    int currentMagic();
    int currentSpeed();
    int currentLevel();

    void equip(Accessory a);
    void unequip(Accessory a);

    void attack(RPGCharacter target);
    void DMG_Receive(int damage);

    void levelUp();

    boolean isAlive();

    void guard();

    void modifyAttack(int amount);
    void modifyDefense(int amount);
    void modifyMagic(int amount);
    void modifySpeed(int amount);

    void status();
}
