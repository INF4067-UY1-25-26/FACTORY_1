package Main;
import FactoryProduitA.FactoryProduitA;
import ProduitA.ProduitA;

public class Main {
    public static void main (String[] args){

        FactoryProduitA produitFactry = new FactoryProduitA();
        ProduitA produitA = null;


        produitA = produitFactry.GetProduitA(FactoryProduitA.TYPE_PRODUIT_A1);
        if (produitA != null) {
            produitA.methodeA();
        }
        produitA = produitFactry.GetProduitA(FactoryProduitA.TYPE_PRODUIT_A2);
        if (produitA != null) {
            produitA.methodeA();    
        }
        produitA = produitFactry.GetProduitA(FactoryProduitA.TYPE_PRODUIT_A3);
        if (produitA != null) {
            produitA.methodeA();    
        }
    }
}
