package model;

import java.util.InputMismatchException;
import java.util.Scanner;

import model.strategy.DifficultStrategyGeneration;
import model.strategy.EasyStrategyGeneration;
import model.strategy.RandomStrategyGeneration;
import model.strategy.StrategyGeneration;

public class Main {

    /*
     * Notation de la correction :
     *
     * Dans les fichiers sources, vous trouverez des commentaires qui commencent par:
     *      - BP: Best Practice, ce sont de simples conseils pour optimiser, rendre plus clair, rien de bien méchant
     *      - Warning: Ce sont de petites erreurs qui peuvent provoquer des bugs, ou un passage qui rend le code illisible
     *      - Error: Ce sont de grosses erreurs, c'est un -1000 points sur la note finale
     */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("\n===================début du jeu===================\n");
            System.out.println(" Donner Votre nom ");
            String name = scanner.next();
            System.out.println(" Bienvenue "+name+" !! ");
            System.out.println(" passe moi le nombre de piece ");
            System.out.println("le nombre de piece: ");
            int nbTotalPiece = scanner.nextInt();
            
            System.out.println(" passe moi la taille de la gride ");
            System.out.println("la hauteur: ");
            int height = scanner.nextInt();
            System.out.println("la largeur: ");
            int width = scanner.nextInt();

            StrategyGeneration strategyGeneration=null;
            String strategy ="";
            do{
                System.out.println(" choisie la difficulté ");
                System.out.println(" cliqué \nF :pour facile\nM :pour moyenne \nD :pour difficile");
                strategy = scanner.next();
            }while (!strategy.equals("F") && !strategy.equals("M") && !strategy.equals("D"));

            switch (strategy) {
                case "F":
                    System.out.println("je suis facile ");
                    strategyGeneration=new EasyStrategyGeneration(nbTotalPiece, height, width);
                    break;
                case "M":
                    System.out.println("je suis moyenne ");
                    strategyGeneration=new RandomStrategyGeneration(nbTotalPiece, height, width);
                    break;
                case "D":
                    System.out.println("je suis difficile ");
                    strategyGeneration=new DifficultStrategyGeneration(nbTotalPiece, height, width);
                    break;
                default:
                    break;
            }

            Player player=new Player(name);
            Game game=new Game(player,strategyGeneration);
            Orchestrator orch = new Orchestrator(game);

            orch.play();
            scanner.close();
        }catch(InputMismatchException e){
        }
    }
    
}
