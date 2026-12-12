public interface RPGCharacter {
    /**
     * Returns character name.
     *
     * Postconditions:
     * - Returns the character's name
     *
     */
    String cname();
    /**
     * Returns current stats value
     *
     * Postconditions:
     * - Return current stat
     *
     */
    int currentHP();
    int currentAttack();
    int currentDefense();
    int currentMagic();
    int currentSpeed();
    int currentLevel();
    /**
     * Equips an accessor*.
     *
     * Preconditions:
     * - access*ry != null
     * - Character is alive
     * Postconditions:
     * - Accesso*y is equipped
     * - Character stats*are increased
     *
     * Side Effects:
     * - One or more stats may change
     */
    void equip(Accessory a);
    /**
     * Removes an equipped acc*ssory.
     *
     * Preconditions:
     * - a*cessory != null
     * - Accessory is currently equipped
     * - Character i* alive
     *
     * Postconditions:
     * - *ccessory is removed
     * - Bonus sta*s are removed
     *
     * Side Effects:
     * - Character stats may decrease
     */
    void unequip(Accessory a);
    /**
     * Attacks the target character.
     *
     * Preconditions:
     * - target != null
     * - Attacker is alive
     * - Target is alive
     *
     * Postconditions:
     * - Target HP is reduced according to damage dealt
     * - Target HP cannot be less than 0
     *
     * Side Effects:
     * - Target HP may change
     *
     */
    void attack(RPGCharacter target);
    /**
     * Receives damage.
     *
     ** Preconditions:
     * - damage >= 0
     *
     * Postconditions:
     * - HP is reduced by damage amount
     * - HP cannot be less than 0
     *
     * Side Effect*:
     * - HP value changes
     *
     */
    void DMG_Receive(int damage);
    /**
     * Increases character level*
     *
     * Postconditions:
     * - Level increases by 1
     * - Base stats incr*ase
     *
     * Side Effects:
     * - Chara*ter stats change
     */
    void levelUp();
    /**
     * Checks whether character is alive.
     *
     * Postconditions:
     * - Returns true if HP >*0
     * - Returns false if HP <= 0
     */
    boolean isAlive();
    /**
     * Enters guard stance.
     *
     * Preconditions:
     * - Character is alive
     *
     * Postconditions:
     * - Character enters guard state
     *
     * Side Effects:
     ** - Future incoming damage may be reduced
     */
    void guard();
    /**
     * Modifies stat value.
     *
     * Postconditions:
     * - Stats increases or decreases by amount
     *
     * Side Effects:
     * - Stats value changes
     *
     */
    void modifyAttack(int amount);
    void modifyDefense(int amount);
    void modifyMagic(int amount);
    void modifySpeed(int amount);
    /**
     * Displays current character status.
     *
     ** Postconditions:
     * - Character information is shown
     *
     * Side Effects:
     * - Output appears on screen or console
     */
    void status();
}
