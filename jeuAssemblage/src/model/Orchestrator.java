package model;
import java.util.Scanner;

import piece.*;

public class Orchestrator {
    private Game game;
    protected String forme;

    public Orchestrator(Game game) {
        this.game = game;
    }

    public void play() {
        while (!game.isOver()) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("\n voila les piece disponible et leurs stock: ");
            System.out.println(game.showPiecesAvailable());
            System.out.println(game.showPlateauPuzzle());
            

            System.out.println(" voulez vous modifier la taille de la grille ?: ");
            System.out.println("Donner la hauteur (positif et pair): ");
            int h = scanner.nextInt();
            if(h>=0 && h%2!=0)
                game.setHeightShape(h); 

            System.out.println("donner la largeur (positif et pair): ");
            int w = scanner.nextInt();
            if(w>=0 )
                game.setWidthShape(w);
            
            System.out.println("\n ci-dessous les piece disponible et leurs stock: ");
            System.out.println(game.showPiecesAvailable());
            System.out.println(game.showPlateauPuzzle());
            
            
            System.out.println(" veillez choisir la piece que vous voulez placer ");
            forme ="";
            do{
                System.out.println("Choisir une forme dans cette liste { I , O , T , L , U }\n");
                System.out.println("Fais attention de ne pas choisir une pièce avec un stock vide !!.\n");
                forme = scanner.next();
            }while (!forme.equals("I") && !forme.equals("O") && !forme.equals("T")&&!forme.equals("L")&&!forme.equals("U")) ;

            PiecePuzzle piece=null;
            switch (forme) {
                case "I":
                    piece=PiecePuzzleFactory.getShapeI(game.getHeightShape(), game.getWidthShape());
                    break;
                case "U":
                    piece=PiecePuzzleFactory.getShapeU(game.getHeightShape(), game.getWidthShape());
                    break;
                case "T":
                    piece=PiecePuzzleFactory.getShapeT(game.getHeightShape(), game.getWidthShape());
                    break;
                case "L":
                    piece=PiecePuzzleFactory.getShapeL(game.getHeightShape(), game.getWidthShape());
                    break;
                case "O":
                    piece=PiecePuzzleFactory.getShapeO(game.getHeightShape(), game.getWidthShape());;
                    break;

                default:
                    break;
            }

            System.out.println(piece);

            System.out.println("\nvoulez vous tourner la piece une autre fois? (répond par Y ou N)");
            String answerRotate = scanner.next();
            while (answerRotate.equals("Y")){
                System.out.println(" voulez vous tourné la piece au sense horaire ou antihoraire (répond par D ou G)");
                String answerDerectionRotate = scanner.next();
                if(answerDerectionRotate.equals("G")){
                    piece.rotateToLeft();
                }else if(answerDerectionRotate.equals("D")){
                    piece.rotateToRight();
                    
                }
                System.out.println(piece.getDirection());
                System.out.println(piece);
                System.out.println("\nvoulez vous tourné la piece une autre fois (répond par Y ou N)");
                answerRotate = scanner.next();
            };


            int xCenter = 0;
            int yCenter = 0;   
            Coordinate center=new Coordinate(xCenter,yCenter);
            do{
                System.out.println("Esseyez de rentrer des cordonné valide \n ");
                System.out.println("Ecrire X_centre: ");
                xCenter = scanner.nextInt(); 
                System.out.println("Ecrire Y_centre: ");
                yCenter = scanner.nextInt();
            
                center.setX(xCenter);
                center.setY(yCenter);
            }while (!game.isValid(piece,center));

            game.placeShape(piece, center);
            System.out.println("Votre Score est :"+game.calculScore());
        }
        System.out.println("================= la partie est finie ===================");
        System.out.println("Votre Score est "+game.calculScore());

    }
}
