import pokemon.*;
import ru.ifmo.se.pokemon.*;
public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();
        Pokemon p1 = new Sunflora("Чувак 1",1);
        Pokemon p2 = new Dratini("Чувак 2",1);
        Pokemon p3 = new Gligar("Чувак 3",1);
        Pokemon p4 = new Kirlia("Чувак 4",1);
        Pokemon p5 = new Pineco("Чувак 5",1);
        Pokemon p6 = new Gardevoir("Чувак 6",1);

        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p4);
        b.addFoe(p3);
        b.addFoe(p5);
        b.addFoe(p6);
        b.go();
        
    }
}

