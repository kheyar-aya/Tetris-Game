NOTES:

*Pour lancer les Tests unitaires: 
--->faut les lancer directement sur le terminal de chaque classe

*Pour lancer Les classes de package PiecePuzzle(Main):
---> il faut lancer la commande "ant run" dans le package piecePuzzle


RM:
Une fois on a lancé ant run dans le package piecePuzzle , le dossier lib de jeuAssemblage va être supprimer et recréer une autre fois , donc on va perdre les librairies de tests,
alors on vous a laissé deux  fichiers.jar(librairies des tests junit) dans  , il faut les remmettre dans lib de jeuAssemblage, Pour pouvoir lancer les tests


*Pour lancer Les classes de package jeuAssemblage(le jeu en ligne de commande):
---> il faut lancer la commande "ant run" dans le package model

*Pour lancer La GUI de package 'view' (le jeu avec l'interface graphique) :
---> il faut lancer la commande "ant run-GUI"

RM
ON a pas pu modifier le nom du package père 'tetris' vers 'livraison'
