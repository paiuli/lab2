package pokemon;

import ru.ifmo.se.pokemon.*;
import moves.special.IceBeam;
import moves.special.SonicBoom;

public final class Gardevoir extends Kirlia{
    public Gardevoir(String name,int level) {
        super(name,level);
        setType(Type.PSYCHIC,Type.FAIRY);
        setStats(68,65,65,125,115,80);
        this.addMove(new IceBeam());
        this.addMove(new SonicBoom());
    }
}