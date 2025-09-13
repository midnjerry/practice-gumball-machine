import exceptions.GumballMachineException;
import models.Gumball;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.GumballFactory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class GumballMachineTest {
    private GumballMachine gumballMachine;
    private GumballFactory gumballFactory;
    private GumballFactory gumballFactoryTrueRandom;
    private Random random;
    @BeforeEach
    void setup() {
        random = mock(Random.class);
        gumballFactory = new GumballFactory(random);
        gumballMachine = new GumballMachine();
        gumballFactoryTrueRandom = new GumballFactory();
    }

    @Test
    void insertCoinShouldThrowExceptionIfCoinSlotIsFull() {
        gumballMachine.insertCoin();
        assertThrows(GumballMachineException.class, gumballMachine :: insertCoin);
    }

    @Test
    void insertCoinShouldReturnTrueWhenCoinSlotIsEmpty(){
        assertTrue(gumballMachine.insertCoin());
    }

    @Test
    void fillWithGumballsShouldThrowExceptionWhenTooManyGumballsAreAdded() {
        List<Gumball> gumballsToAdd = new ArrayList<>();
        for (int i = 0; i < GumballMachine.MAX_CAPACITY_GUMBALLS_INVENTORY + 1; i++) {
            gumballsToAdd.add(gumballFactory.create());
        }
        assertThrows(GumballMachineException.class, () -> gumballMachine.fillWithGumballs(gumballsToAdd));
    }

    @Test
    void fillWithGumballsShouldBeAbleToAddMaxCapacityOfGumballs(){
        List<Gumball> gumballsToAdd = new ArrayList<>();
        for (int i = 0; i < GumballMachine.MAX_CAPACITY_GUMBALLS_INVENTORY; i++) {
            gumballsToAdd.add(gumballFactory.create());
        }
        assertEquals(GumballMachine.MAX_CAPACITY_GUMBALLS_INVENTORY, gumballMachine.fillWithGumballs(gumballsToAdd));
    }

    @Test
    void turnCrankShouldThrowExceptionWhenInventoryIsEmpty() {
        assertThrows(GumballMachineException.class, gumballMachine :: turnCrank);
    }

    @Test
    void turnCrankShouldThrowExceptionWhenCoinsCollectedExceedsCapacity() {
        List<Gumball> gumballsToAdd = new ArrayList<>();
        for (int i = 0; i < GumballMachine.MAX_CAPACITY_COINS; i++) {
            gumballsToAdd.add(gumballFactory.create());
            gumballMachine.fillWithGumballs(gumballsToAdd);
            gumballsToAdd.remove(0);
            gumballMachine.insertCoin();
            gumballMachine.turnCrank();
            gumballMachine.retrieveGumballsFromCollector();
        }
        gumballsToAdd.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(gumballsToAdd);
        gumballMachine.insertCoin();
        assertThrows(GumballMachineException.class, gumballMachine :: turnCrank);
    }

    @Test
    void turnCrankShouldThrowExceptionWhenGumballsInCollectorExceedsCapacity() {
        List<Gumball> gumballsToAdd = new ArrayList<>();
        for (int i = 0; i < GumballMachine.MAX_CAPACITY_GUMBALLS_COLLECTOR; i++) {
            gumballsToAdd.add(gumballFactory.create());
            gumballMachine.fillWithGumballs(gumballsToAdd);
            gumballsToAdd.remove(0);
            gumballMachine.insertCoin();
            gumballMachine.turnCrank();
        }
        gumballsToAdd.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(gumballsToAdd);
        gumballsToAdd.remove(0);
        gumballMachine.insertCoin();
        assertThrows(GumballMachineException.class, gumballMachine :: turnCrank);

    }

    @Test
    void turnCrankShouldThrowExceptionWhenCoinSlotIsEmpty() {
        List<Gumball> addedGumballs = new ArrayList<>();
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        assertThrows(GumballMachineException.class, gumballMachine :: turnCrank);
    }

    @Test
    void turnCrankShouldReturnTrueWhenMachineNotEmptyAndCoinInSlot(){
        List<Gumball> addedGumballs = new ArrayList<>();
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        assertTrue(gumballMachine.turnCrank());
    }

    @Test
    void retrieveGumballsFromCollectorShouldReturnCollectedGumballs() {
        List<Gumball> addedGumballs = new ArrayList<>();
        addedGumballs.add(gumballFactoryTrueRandom.create());
        addedGumballs.add(gumballFactoryTrueRandom.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals(addedGumballs, collectedGumballs);
    }
    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetARedGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(0);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("red", collectedGumballs.get(0).getColor());
    }
    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetAWhiteGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(1);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("white", collectedGumballs.get(0).getColor());
    }

    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetABlueGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(2);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("blue", collectedGumballs.get(0).getColor());
    }
    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetAYellowGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(3);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("yellow", collectedGumballs.get(0).getColor());
    }

    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetAGreenGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(4);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("green", collectedGumballs.get(0).getColor());
    }

    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetAPurpleGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(5);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("purple", collectedGumballs.get(0).getColor());
    }

    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetABlackGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(6);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("black", collectedGumballs.get(0).getColor());
    }
    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetAPinkGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(7);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("pink", collectedGumballs.get(0).getColor());
    }
    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetATealGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(8);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("teal", collectedGumballs.get(0).getColor());
    }

    @Test
    void retrieveGumballsFromCollectorShouldBeAbleToGetAOrangeGumball() {
        List<Gumball> addedGumballs = new ArrayList<>();
        when(random.nextInt(10)).thenReturn(9);
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        List<Gumball> collectedGumballs = new ArrayList<>();
        collectedGumballs = gumballMachine.retrieveGumballsFromCollector();
        assertEquals("orange", collectedGumballs.get(0).getColor());
    }

    @Test
    void collectCoinsShouldReturnTotalCoinsCollectedOfOneAfterOneSuccessfulCrank() {
        List<Gumball> addedGumballs = new ArrayList<>();
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        assertEquals(1, gumballMachine.collectCoins());
    }
    @Test
    void collectCoinsShouldReturnZeroAfterRemovingCoins() {
        List<Gumball> addedGumballs = new ArrayList<>();
        addedGumballs.add(gumballFactory.create());
        gumballMachine.fillWithGumballs(addedGumballs);
        gumballMachine.insertCoin();
        gumballMachine.turnCrank();
        gumballMachine.collectCoins();
        assertEquals(0, gumballMachine.collectCoins());
    }

    @Test
    void isMachineEmptyShouldReturnTrueIfMachineEmpty() {
        assertTrue(gumballMachine.isMachineEmpty());
    }

    @Test
    void isGumballCollectorEmptyShouldReturnTrueIfCollectorEmpty() {

        assertTrue(gumballMachine.isGumballCollectorEmpty());
    }

    @Test
    void isGumballCollectorEmpty() {
        assertTrue(gumballMachine.isGumballCollectorEmpty());
    }
}