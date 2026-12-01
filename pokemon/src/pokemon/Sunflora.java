package pokemon;

import ru.ifmo.se.pokemon.*;
import moves.status.Telekinesis;
import moves.status.Amnesia;
import moves.status.DoubleTeam;
import moves.status.Recover;

public final class Sunflora extends Pokemon{
    public Sunflora(String name,int level) {
        super(name,level);
        setType(Type.GRASS);
        setStats(75,75,55,105,85,30);
        this.addMove(new Telekinesis());
        this.addMove(new Amnesia());
        this.addMove(new DoubleTeam());
        this.addMove(new Recover());
    }
}