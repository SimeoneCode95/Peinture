/*Authors : Simeone Stellato and Alpha Louda Baldet
  Date : 13 septembre 2023
  Project :  Calculateur de surface pour un projet de peinture
 */

import java.util.*;

public class Peinture {
    //Définition des variables
    int longueur;
    int hauteur;
    int largueur;

    int Surfaces_murs;

    double litresNeeded = 24.36;

    double prixParLitre = 10.0;

    double coutTotal = 24.36 * 10.0;



    public Peinture(int myLongueur, int myHauteur, int myLargueur){
        longueur = myLongueur;
        hauteur = myHauteur;
        largueur = myLargueur;
    }
    //Méthodes Get pour prendre l'information
    public int getLongueur(){
        return longueur;
    }

    public int getLargueur(){
        return largueur;
    }

    public int getHauteur(){
        return hauteur;
    }
    //Méthodes Set pour initialiser l'information récolter
    public void setLongueur(int myLongueur){
        longueur = myLongueur;
    }

    public void setLargueur(int myLargueur){
        largueur = myLargueur;
    }

    public void setHauteur(int myHauteur){
        hauteur = myHauteur;
    }
    //Méthode pour faire print le résultat du calcul de la surface de la pièce
    public String toString(){
        return "La hauteur est : " + hauteur + ", La longueur est : " + longueur + " La largueur est : " + largueur +
                ", La surface des murs est : " + Surfaces_murs + " pied3";
    }
    //Méthode pour calculer la surface de la pièce
    public void calculSurface(){
        Surfaces_murs = ((longueur * hauteur) * 2) + ((largueur * hauteur) * 2);

    }
    //Méthode pour convertir la surface de la pièce qui est en pied cube en litres de peinture
    public double calculLitres(){
        return (double) Surfaces_murs * 0.028;
    }

    public double coutTotal(){
        return (double) litresNeeded * prixParLitre;
    }


    public static void main(String[] args) {
        Scanner lectureClavier = new Scanner(System.in);

        System.out.println("Entrez la longueur de la chambre :  ");
        int myLongueur = lectureClavier.nextInt();

        System.out.println("Entrez la hauteur de la chambre :  ");
        int myHauteur = lectureClavier.nextInt();

        System.out.println("Entrez la largueur de la chambre :  ");
        int myLargueur = lectureClavier.nextInt();

        Peinture chambre = new Peinture(myLongueur, myHauteur, myLargueur);

        chambre.calculSurface();

        //Calcul du nombre de libre qu'on a besoin pour peinturer la pièce
        double litresNeeded = chambre.calculLitres();

        //Section du code qui va montrer le nombre de litre néccessaire pour peinturer la chambre
        System.out.println(chambre);
        System.out.println("Nombre de litres de peinture néccessaire pour peinture la chambre est : " + litresNeeded + " litres");
        System.out.println("Le cout total pour peindre la chambre est : " + chambre.coutTotal + " dollars");

        lectureClavier.close();
    }
}

//Entrez la longueur de la chambre :
//20
//Entrez la hauteur de la chambre :
//15
//Entrez la largueur de la chambre :
//9
//La hauteur est : 15, La longueur est : 20 La largueur est : 9, La surface des murs est : 870 pied3
//Nombre de litres de peinture néccessaire pour peinture la chambre est : 24.36 litres
//Le cout total pour peindre la chambre est : 243.6 dollars