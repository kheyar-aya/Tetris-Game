package model.strategy;

import java.util.HashMap;

import model.PlateauPuzzle;

/**
 * L'interface StrategyGeneration définit le contrat pour les différentes stratégies
 * de génération de plateau de jeu et de pièces de puzzle pour un jeu d'assemblage.
 */
public interface StrategyGeneration {
    /**
     * Méthode d'interface pour obtenir le compte des différentes formes de pièces générées.
     *
     * @return Le compte des différentes formes de pièces générées.
     */
    public HashMap<String, Integer>  getCountMap();

    /**
     * Méthode d'interface pour obtenir le plateau de jeu généré.
     *
     * @return Le plateau de jeu généré.
     */
    public PlateauPuzzle getPlateauPuzzle();
}
