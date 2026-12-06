public class MagicEarRing implements EarRing {

    @Override
    public String aname() {
        return "Magic EarRing";
    }

    @Override
    public int getHPBonus() {
        return 0;
    }

    @Override
    public int getAttackBonus() {
        return 0;
    }

    @Override
    public int getDefenseBonus() {
        return 0;
    }

    @Override
    public int getMagicBonus() {
        return 15;
    }

    @Override
    public int getSpeedBonus() {
        return 0;
    }
}
