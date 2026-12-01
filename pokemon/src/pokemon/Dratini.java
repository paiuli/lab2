package pokemon;

import ru.ifmo.se.pokemon.*;
import moves.status.Swagger;
import moves.status.Rest;
import moves.status.PoisonPowder;

public final class Dratini extends Pokemon{
    public Dratini(String name,int level){
        super(name,level);
        setType(Type.DRAGON);
        setStats(41,64,45,50,50,50);
        this.addMove(new Swagger());
        this.addMove(new Rest());
        this.addMove(new PoisonPowder());
    }
}