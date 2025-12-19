package FactoryProduitA;
import ProduitA.ProduitA;

public class FactoryProduitA {
    public static final int TYPE_PRODUIT_A1 = 1;
    public static final int TYPE_PRODUIT_A2 = 2;
    public static final int TYPE_PRODUIT_A3 = 3;


    public ProduitA GetProduitA(int typeProduit){

        ProduitA produitA = null;
        switch(typeProduit){
            case TYPE_PRODUIT_A1:
                produitA = new ProduitA1.ProduitA1();
                break;
            case TYPE_PRODUIT_A2:
                produitA = new ProduitA2.ProduitA2();
                break;
            case TYPE_PRODUIT_A3:
                produitA = new ProduitA3.ProduitA3();
                break;
            default:
                System.out.println("Type de produit inconnu");
                break;
        }
        return produitA;
    }
}
