import models.Gumball;
import util.GumballFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Random random = new Random();
        GumballFactory gumballFactory = new GumballFactory(random);
        GumballMachine gumballMachine= new GumballMachine();
        List<Gumball> gumballs = new ArrayList<>();
        List<Gumball> collectedGumballs = new ArrayList<>();
        long collectedCoins = 0;

        for (int i = 0; i < 100; i++) {
            gumballs.add(gumballFactory.create());
        }

        gumballMachine.fillWithGumballs(gumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        collectedCoins = gumballMachine.collectCoins();
    }
}
