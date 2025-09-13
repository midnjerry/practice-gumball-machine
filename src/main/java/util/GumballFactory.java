package util;

import models.Gumball;

import java.util.Random;

public class GumballFactory {
    private final Random random;
    public GumballFactory(Random random) {
        this.random = random;
    }
    public GumballFactory() {
        this.random = new Random();
    }
    public Gumball create(){
        Gumball gumball;
        int colorSelector = random.nextInt(10);
        switch (colorSelector) {
            case 0: return gumball = new Gumball("red");
            case 1: return gumball = new Gumball("white");
            case 2: return gumball = new Gumball("blue");
            case 3: return gumball = new Gumball("yellow");
            case 4: return gumball = new Gumball("green");
            case 5: return gumball = new Gumball("purple");
            case 6: return gumball = new Gumball("black");
            case 7: return gumball = new Gumball("pink");
            case 8: return gumball = new Gumball("teal");
            default: return gumball = new Gumball("orange");
        }
    }
}
