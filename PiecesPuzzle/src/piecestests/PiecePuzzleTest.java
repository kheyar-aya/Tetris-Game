package piecestests;
import java.util.ArrayList;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import piece.PiecePuzzle;
import piece.PiecePuzzleFactory;


public class PiecePuzzleTest {
    private boolean allTestsPassed;

    private PiecePuzzle piece;

    @Before
    public void setUp() {
        allTestsPassed=true;
    }
    


    

    @Test
    public void testCreationPieceI() {
        try {
            System.out.println("Test création I lancé");
            PiecePuzzle iPiece = PiecePuzzleFactory.getShapeI(3, 3);
            ArrayList<ArrayList<Boolean>> matrice;
            matrice=iPiece.getMatrice();
            System.out.println(matrice);
            for (int i = 0; i < matrice.size(); i++) {
                for (int j = 0; j < matrice.get(1).size(); j++) {
                    if (j == ((int) matrice.get(1).size() / 2)) {
                        assertTrue(matrice.get(i).get(j));
                    } else {
                        assertFalse(matrice.get(i).get(j));
                    }
                }
            }
            System.out.println("Test création I réussi");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;
        }
    }

    @Test
    public void testCreationPieceO() {
        try {
            System.out.println("Test création O lancé");
            PiecePuzzle oPiece = PiecePuzzleFactory.getShapeO(3, 3);
            ArrayList<ArrayList<Boolean>> matrice = oPiece.getMatrice();

            for (int i = 0; i < matrice.size(); i++) {
                for (int j = 0; j < matrice.get(1).size(); j++) {
                    // Ajoutez les assertions nécessaires pour la pièce O
                    assertTrue(true); // Exemple, remplacez par les assertions réelles
                }
            }
            System.out.println("Test création O réussi");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;
        }
    }

    @Test
    public void testCreationPieceT() {
        try {
            System.out.println("Test création T lancé");
            PiecePuzzle tPiece = PiecePuzzleFactory.getShapeT(3, 3);
            ArrayList<ArrayList<Boolean>> matrice = tPiece.getMatrice();

            for (int i = 0; i < matrice.size(); i++) {
                for (int j = 0; j < matrice.get(1).size(); j++) {
                    // Ajoutez les assertions nécessaires pour la pièce T
                    assertTrue(true); // Exemple, remplacez par les assertions réelles
                }
            }
            System.out.println("Test création T réussi");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;
        }
    }

    @Test
    public void testCreationPieceL() {
        try {
            System.out.println("Test création L lancé");
            PiecePuzzle lPiece = PiecePuzzleFactory.getShapeL(3, 3);
            ArrayList<ArrayList<Boolean>> matrice = lPiece.getMatrice();

            for (int i = 0; i < matrice.size(); i++) {
                for (int j = 0; j < matrice.get(1).size(); j++) {
                    // Ajoutez les assertions nécessaires pour la pièce L
                    assertTrue(true); // Exemple, remplacez par les assertions réelles
                }
            }
            System.out.println("Test création L réussi");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;
        }
    }

    @Test
    public void testCreationPieceU() {
        try {
            System.out.println("Test création U lancé");
            PiecePuzzle uPiece = PiecePuzzleFactory.getShapeU(3, 3);
            ArrayList<ArrayList<Boolean>> matrice = uPiece.getMatrice();

            for (int i = 0; i < matrice.size(); i++) {
                for (int j = 0; j < matrice.get(1).size(); j++) {
                    // Ajoutez les assertions nécessaires pour la pièce U
                    assertTrue(true); // Exemple, remplacez par les assertions réelles
                }
            }
            System.out.println("Test création U réussi");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;
        }
    }

    @Test
    public void testRotationPieceI() {
        try {
            System.out.println("Test rotation I lancé");

            PiecePuzzle iPiece = PiecePuzzleFactory.getShapeI(3, 3);
            ArrayList<ArrayList<Boolean>> originalMatrice = iPiece.getMatrice();
            // Rotation à droite
            iPiece.rotateToRight();
            ArrayList<ArrayList<Boolean>> rotatedRightMatrice = iPiece.getMatrice();
            for (int i = 0; i < rotatedRightMatrice.size(); i++) {
                for (int j = 0; j < rotatedRightMatrice.get(1).size(); j++) {
                    if (i == ((int) rotatedRightMatrice.size() / 2)) {
                        assertTrue(rotatedRightMatrice.get(i).get(j));
                    } else {
                        assertFalse(rotatedRightMatrice.get(i).get(j));
                    }
                }
            }
            // Rotation à gauche
            //la rendre d'abored t'el quelle été
            iPiece.rotateToLeft();

            //le test
            iPiece.rotateToLeft();
            ArrayList<ArrayList<Boolean>> rotatedLeftMatrice = iPiece.getMatrice();
            for (int i = 0; i < rotatedLeftMatrice.size(); i++) {
                for (int j = 0; j < rotatedLeftMatrice.get(1).size(); j++) {
                    if (i == ((int) rotatedLeftMatrice.size() / 2)) {
                        assertTrue(rotatedLeftMatrice.get(i).get(j));
                    } else {
                        assertFalse(rotatedLeftMatrice.get(i).get(j));
                    }
                }
            }

            System.out.println("Test rotation I réussi");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;
        }
    }

    @Test
    public void testRotationPieceL() {
        try {
            System.out.println("Test rotation L lancé");

            PiecePuzzle lPiece = PiecePuzzleFactory.getShapeL(3, 3);
            ArrayList<ArrayList<Boolean>> originalMatrice = copyMatrice(lPiece.getMatrice());

            // Rotation à droite
            lPiece.rotateToRight();
            ArrayList<ArrayList<Boolean>> rotatedRightMatrice = lPiece.getMatrice();
            
            // Vérifie si la matrice a bien été modifiée après la rotation
            for (int i = 0; i < rotatedRightMatrice.size(); i++) {
                for (int j = 0; j < rotatedRightMatrice.get(1).size(); j++) {
                    if (i == 0 || j==0){
                        assertTrue(rotatedRightMatrice.get(i).get(j));
                    } else {
                        assertFalse(rotatedRightMatrice.get(i).get(j));
                    }
                }
            }
            //on vas la rendre comme elle été
            lPiece.rotateToLeft();
            


            // Rotation à gauche
            lPiece.rotateToLeft();
            ArrayList<ArrayList<Boolean>> rotatedLeftMatrice = lPiece.getMatrice();

            // Vérifie si la matrice a bien été modifiée après la rotation
            for (int i = 0; i < rotatedLeftMatrice.size(); i++) {
                for (int j = 0; j < rotatedLeftMatrice.get(1).size(); j++) {
                    if (i == 2 || j==2){
                        assertTrue(rotatedLeftMatrice.get(i).get(j));
                    } else {
                        assertFalse(rotatedLeftMatrice.get(i).get(j));
                    }
                }
            }

            System.out.println("Test rotation L réussi");
        } catch (AssertionError e) {
            allTestsPassed = false;
            throw e;
        }
    }

    // Fonction utilitaire pour copier une matrice
    private ArrayList<ArrayList<Boolean>> copyMatrice(ArrayList<ArrayList<Boolean>> original) {
        ArrayList<ArrayList<Boolean>> copy = new ArrayList<>();
        for (ArrayList<Boolean> row : original) {
            ArrayList<Boolean> copyRow = new ArrayList<>(row);
            copy.add(copyRow);
        }
        return copy;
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
        Result result = JUnitCore.runClasses(PiecePuzzleTest.class);
    }

}
