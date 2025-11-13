package jeuAssemblagetests;

import model.*;
import model.strategy.EasyStrategyGeneration;
import model.strategy.StrategyGeneration;
import piece.*;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;


public class GameTest {
    private boolean allTestsPassed;
    private Game game;

    @Before
    public void setUp() {
        EasyStrategyGeneration easy=new EasyStrategyGeneration(10, 10, 10);
        Player player = new Player("TestPlayer");
        game = new Game(player,easy);
        allTestsPassed = true;
    }

    @Test
    public void testPlaceValidShape() {
        try {
            // test is valid
            System.out.println("testisValid lunched");
            PiecePuzzle validPieceI = PiecePuzzleFactory.getShapeI(3, 5);
            PiecePuzzle validPieceT = PiecePuzzleFactory.getShapeI(3, 5);
            PiecePuzzle validPieceO = PiecePuzzleFactory.getShapeI(3, 5);
            Coordinate validCenter = new Coordinate(2, 2);
            Coordinate inValidCenter = new Coordinate(0, 0);
            Coordinate inValidCenter2 = new Coordinate(-1, -1);
            
            assertTrue(game.isValid(validPieceI, validCenter));
            assertFalse(game.isValid(validPieceI, inValidCenter));
            assertFalse(game.isValid(validPieceI, inValidCenter2));
            assertTrue(game.isValid(validPieceT, validCenter));
            assertFalse(game.isValid(validPieceT, inValidCenter));
            assertFalse(game.isValid(validPieceT, inValidCenter2));
            assertTrue(game.isValid(validPieceO, validCenter));
            assertFalse(game.isValid(validPieceO, inValidCenter));
            assertFalse(game.isValid(validPieceO, inValidCenter2));
            assertFalse(game.plateauPuzzle.trayEstPlein(-1, -1));
             System.out.println("testisValid passed");

        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;
        }

    }

    
    @Test
    public void testIsOver() {
        try {
            System.out.println("isOver lunched");
            game.setContinueP(false);
            assertTrue(game.isOver());
            game.setContinueP(true);
            assertFalse(game.isOver());
            // verifier si is pover si les stocks sont epuisé
            for (String key : game.getMapPieces().keySet()) {
                game.getMapPieces().put(key, 0);
            }
            assertTrue(game.isOver());

            System.out.println("isOver passed");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;

        }
    }


    @Test
    public void testStockEpuised() {
        try {

            System.out.println("TestStockEpuised lunched");

            for (String key : game.getMapPieces().keySet()) {
                game.getMapPieces().put(key, 0);
            }

            assertTrue(game.stockEpuised());

            
            System.out.println("testSTockEpuised passed");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;

        }
    }

    @Test
    public void testDepasserGrilleForShapeT() {

        try {
        System.out.println("testDepassGrille lunched");
        assertFalse(game.notDepasserGrille(PiecePuzzleFactory.getShapeI(3, 5), new Coordinate(0, 5)));
        assertFalse(game.notDepasserGrille(PiecePuzzleFactory.getShapeI(3, 5), new Coordinate(13, 0)));
        assertFalse(game.notDepasserGrille(PiecePuzzleFactory.getShapeO(3, 3), new Coordinate(10, 7)));
        assertFalse(game.notDepasserGrille(PiecePuzzleFactory.getShapeT(3, 3), new Coordinate(11, 8)));
        
        assertTrue(game.notDepasserGrille(PiecePuzzleFactory.getShapeO(5, 7), new Coordinate(5, 5)));
        assertTrue(game.notDepasserGrille(PiecePuzzleFactory.getShapeO(3, 3), new Coordinate(4, 5)));
        assertTrue(game.notDepasserGrille(PiecePuzzleFactory.getShapeO(5, 3), new Coordinate(6, 4)));
        assertTrue(game.notDepasserGrille(PiecePuzzleFactory.getShapeO(5, 5), new Coordinate(3, 3)));    
        System.out.println("testDepassGrille passed");
        }catch (AssertionError e) {
            allTestsPassed=false;
            throw e;
        }

    }






    @Test
    public void testHasCollision() {
        try {
            
        System.out.println("testHasColision lunched"); 
        Player p=new Player("test");
        StrategyGeneration st=new EasyStrategyGeneration(50,15,10);
        Game g=new Game(p, st);

        PiecePuzzle shapeIWithoutCollision = PiecePuzzleFactory.getShapeI(3, 3);
        Coordinate c1=new Coordinate(2, 2);
        assertTrue(g.notHasCollision(shapeIWithoutCollision, c1));
        g.placeShape(shapeIWithoutCollision, c1);
        PiecePuzzle shapeIWithCollision =PiecePuzzleFactory.getShapeT(3,5);

        Coordinate c2=new Coordinate(2, 3);
        assertFalse(g.notHasCollision(shapeIWithCollision, c2));   
        System.out.println("testHasColision passed");  

    } catch (AssertionError e) {
            allTestsPassed=false;
            throw e;
        }
    }
    



    @After
    public void tearDown() {
        if (allTestsPassed) {
            System.out.println("All tests passed successfully!***************\n");
        } else {
            System.out.println("At least one test failed***\n");
        }
    }

    public static void main(String[] args) {
        // Exécuter les tests avec JUnit
        Result result = JUnitCore.runClasses(GameTest.class);
    }


}
