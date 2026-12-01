package pokemon;

import ru.ifmo.se.pokemon.*;
import moves.status.Swagger;
import moves.status.Rest;
import moves.status.PoisonPowder;
import moves.special.HyperBeam;

public final class Gligar extends Pokemon{
    public Gligar(String name,int level){
        super(name, level);
        setType(Type.GROUND,Type.FLYING);
        setStats(65,75,105,35,65,85);
        this.addMove(new Swagger());
        this.addMove(new Rest());
        this.addMove(new PoisonPowder());
        this.addMove(new HyperBeam());
    }
}
