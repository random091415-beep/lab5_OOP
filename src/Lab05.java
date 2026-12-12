public class Lab05 {

    public static void main(String[] args) {

        Knight stark = new Knight("Stark");
        Wizard fern = new Wizard("Fern");

        AttackRing ring = new AttackRing();
        SwiftBracelet bracelet = new SwiftBracelet();

        stark.equip(ring);
        fern.equip(bracelet);
        stark.levelUp();
        stark.levelUp();
        stark.levelUp();
        stark.levelUp();
        stark.levelUp();
        stark.levelUp();

        stark.status();
        fern.status();

        stark.lightningStrike(fern);
        stark.lightningStrike(fern);

        fern.zoltrakk(stark);

        stark.status();
        fern.status();
    }
}
