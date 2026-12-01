package pokemon;

import ru.ifmo.se.pokemon.*;
import moves.special.DreamEater;
import moves.status.Rest;
import moves.special.IceBeam;

public final class Pineco extends Pokemon{
    public Pineco(String name,int level) {
        super(name,level);
        setType(Type.BUG);
        setStats(50,65,90,35,35,15);
        this.addMove(new DreamEater());
        this.addMove(new Rest());
        this.addMove(new IceBeam());
    }
}