import exceptions.GumballMachineException;
import models.Gumball;

import java.util.ArrayList;
import java.util.List;

public class GumballMachine {
    public static final int MAX_CAPACITY_GUMBALLS_INVENTORY = 100;
    public static final int MAX_CAPACITY_GUMBALLS_COLLECTOR = 20;
    public static final int MAX_CAPACITY_COINS = 500;
    private boolean isCoinSlotFull;
    private int coinsCollected;
    private final List<Gumball> gumballsInInventory;
    private final List<Gumball> gumballsInCollector;
    public GumballMachine() {
        this.isCoinSlotFull = false;
        coinsCollected = 0;
        gumballsInInventory = new ArrayList<>();
        gumballsInCollector = new ArrayList<>();
    }
    public boolean insertCoin() {
        if(isCoinSlotFull) {
            throw new GumballMachineException("Coin slot is already full.");
        }
        isCoinSlotFull = true;
        return isCoinSlotFull;
    }

    public int fillWithGumballs(List<Gumball> gumballs) {
        if(gumballsInInventory.size() + gumballs.size() > MAX_CAPACITY_GUMBALLS_INVENTORY) {
            throw new GumballMachineException("Too many gumballs are trying to be added past the capacity.");
        }
        gumballsInInventory.addAll(gumballs);
        System.out.println("A total of " + gumballs.size() + " Gumballs have been added to the machine.");
        return gumballsInInventory.size();
    }

    public boolean turnCrank(){
        if(gumballsInInventory.isEmpty()){
            throw new GumballMachineException("There are no gumballs.");
        }
        if(isCoinSlotFull) {
            if(coinsCollected >= MAX_CAPACITY_COINS) {
                throw new GumballMachineException("There are too many coins in the machine!");
            }
            if(gumballsInCollector.size() >= MAX_CAPACITY_GUMBALLS_COLLECTOR) {
                throw new GumballMachineException("There are too many gumballs in the collector");
            }
            coinsCollected++;
            gumballsInCollector.add(gumballsInInventory.remove(0));
            isCoinSlotFull = false;
            System.out.println("CLANK! A gumball is in the collector!");
        } else {
            throw new GumballMachineException("There is no coin in the coin slot!");
        }
        return true;
    }

    public List<Gumball> retrieveGumballsFromCollector() {
        List<Gumball> gumballsReturned = new ArrayList<>();
        while(!gumballsInCollector.isEmpty()) {
            gumballsReturned.add(gumballsInCollector.remove(0));
        }
        System.out.println("Gumballs have been removed from the collector.");
        return gumballsReturned;
    }

    public long collectCoins() {
        long coinsReturn = coinsCollected;
        coinsCollected = 0;
        System.out.println("Total coins collected: " + coinsReturn);
        return coinsReturn;
    }

    public boolean isMachineEmpty() {
        return gumballsInInventory.isEmpty();
    }
    public boolean isGumballCollectorEmpty() {
        return gumballsInCollector.isEmpty();
    }










}
