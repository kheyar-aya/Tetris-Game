package jeuAssemblagetests;

import model.*;
import piece.*;
import static org.junit.Assert.assertTrue;


import static org.junit.Assert.assertFalse;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;


public class PlateauPuzzleTest {
    private PlateauPuzzle plateauPuzzle;
    private boolean allTestsPassed;

    @Before
    public void setUp() {
        
        allTestsPassed = true;
    }

    @Test
    public void testTrayEstPlein() {
        plateauPuzzle = new PlateauPuzzle(5, 5);
        try{
            System.out.println("testTrayEstPlein lunched");
            
            //modifier le plateau
            plateauPuzzle.getGride().get(1).set(1, true); 
            plateauPuzzle.getGride().get(2).set(2, true);
            plateauPuzzle.getGride().get(3).set(3, true);
            for(int i =0 ; i<plateauPuzzle.getGride().size();i++){
                for (int j = 0; j < plateauPuzzle.getGride().get(1).size(); j++) {
                    if(i==j && i<4 && i>0){
                        assertTrue(plateauPuzzle.trayEstPlein(i, j));
                    }else{
                        assertFalse(plateauPuzzle.trayEstPlein(i, j));
                    }
                }
            }
            System.out.println("testTrayEstPlein passed");
        }catch(AssertionError e){
    
        allTestsPassed=false;
            throw e;
        }
    }

    @Test
    public void testPutPiece() {
        plateauPuzzle = new PlateauPuzzle(4, 4);
        try {
            System.out.println("testPutPiece lunched");
            
            PiecePuzzle shapeI = PiecePuzzleFactory.getShapeI(3, 3);
            Coordinate center = new Coordinate(2, 2);
            
            plateauPuzzle.putPiece(shapeI, center);  
            // Vérifier l'état du plateauPuzzle après l'appel à putPiece
            for (int i = 0; i < plateauPuzzle.getGride().size(); i++) {
                for (int j = 0; j < plateauPuzzle.getGride().get(1).size(); j++) {
                    if(j==2 && i!=3){
                        assertTrue(plateauPuzzle.trayEstPlein(i, j));
                    }else{
                        assertFalse(plateauPuzzle.trayEstPlein(i, j));
                    }
                }
            }
          
            System.out.println("testPutPiece passed");
        } catch (AssertionError e) {
            allTestsPassed=false;
            throw e;
        }
    }





     
    @After
    public void tearDown() {
        if (allTestsPassed) {
            System.out.println("All tests passed successfully!*****\n");
        } else {
            System.out.println("At least one test failed***\n");
        }
    }

    public static void main(String[] args) {
        // Exécuter les tests avec JUnit
        Result result = JUnitCore.runClasses(PlateauPuzzleTest.class);
    }

}