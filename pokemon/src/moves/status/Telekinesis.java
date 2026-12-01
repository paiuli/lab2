package moves.status;
import ru.ifmo.se.pokemon.*;

public class Telekinesis extends StatusMove {
    public Telekinesis() {
        super(Type.PSYCHIC, 0, 80);
    }
    @Override
    protected void applyOppEffects(Pokemon p) {
        p.addEffect(new Effect().turns(3).stat(Stat.EVASION, -6));
    }
    @Override
    protected String describe() {
        return "использует Telekinesis";
    }
}
