package moves.special;
import ru.ifmo.se.pokemon.*;

public class HyperBeam extends SpecialMove {
    public HyperBeam() {
        super(Type.NORMAL, 150, 90);
    }
    @Override
    protected void applySelfEffects(Pokemon p) {
        p.addEffect(new Effect().turns(2).attack(0));
    }
    @Override
    protected String describe() {
        return "использует Hyper Beam";
    }
}
