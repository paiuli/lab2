
package moves.special;
import ru.ifmo.se.pokemon.*;

public class DreamEater extends SpecialMove {
    private Pokemon attacker;
    public DreamEater() {
        super(Type.PSYCHIC, 100, 100);
    }
    @Override
    protected boolean checkAccuracy(Pokemon att, Pokemon def) {
        attacker = att;
        return def.getCondition() == Status.SLEEP
                && super.checkAccuracy(att, def);
    }
    @Override
    protected void applyOppDamage(Pokemon def, double damage) {
        super.applyOppDamage(def, damage);
        if (attacker != null) {
            attacker.setMod(Stat.HP, -(int) (damage / 2));
        }
    }
    @Override
    protected String describe() {
        return "использует Dream Eater";
    }
}
