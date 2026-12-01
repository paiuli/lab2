package pokemon;

import ru.ifmo.se.pokemon.*;
import moves.special.DreamEater;
import moves.status.Rest;

public  class Kirlia extends Pokemon{
    public Kirlia(String name,int level) {
        super(name, level);
        setType(Type.PSYCHIC,Type.FAIRY);
        setStats(38,35,35,65,55,50);
        this.addMove(new DreamEater());
        this.addMove(new Rest());
    }
}