package jeuAssemblagetests;

import org.junit.runner.JUnitCore;
import org.junit.runner.Result;

public class MainTest {
    public static void main(String[] args) {
        Result result1 = JUnitCore.runClasses(PlateauPuzzleTest.class);
    
        Result result2 = JUnitCore.runClasses(GameTest.class);
        
    }
}