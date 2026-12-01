package moves.status;
import ru.ifmo.se.pokemon.*;

public class Rest extends StatusMove {
    public Rest() {
        super(Type.PSYCHIC, 0, 100);
    }
    @Override
    protected void applySelfEffects(Pokemon p) {
        p.setMod(Stat.HP, (int) (p.getHP() - p.getStat(Stat.HP)));
        Effect.sleep(p);
    }
    @Override
    protected String describe() {
        return "использует Rest";
    }
}
