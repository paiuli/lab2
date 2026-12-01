package moves.special;
import ru.ifmo.se.pokemon.*;

public class SonicBoom extends SpecialMove {
    public SonicBoom() {
        super(Type.NORMAL, 1, 90);
    }
    @Override
    protected void applyOppDamage(Pokemon p, double damage) {
        if (!p.hasType(Type.GHOST)) {
            p.setMod(Stat.HP, 20);
        }
    }
    @Override
    protected String describe() {
        return "использует Sonic Boom";
    }
}
