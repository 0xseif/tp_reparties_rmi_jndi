package com.sayf;

import java.rmi.Naming;

public class ClientBanque {
    public static void main(String[] args) {
        try {
            Banque banque = (Banque) Naming.lookup("rmi://localhost:1099/banqueService");
            
            System.out.println("Solde initial : " + banque.consulterSolde());
            
            double depot = 100.0;
            banque.deposer(depot);
            System.out.println("Dépôt de " + depot + " effectué");
            
            double retrait = 200.0;
            banque.retirer(retrait);
            System.out.println("Retrait de " + retrait + " effectué");
            
            System.out.println("Solde final : " + banque.consulterSolde());
            
        } catch (Exception e) {
            System.err.println("Erreur du client : " + e.toString());
            e.printStackTrace();
        }
    }
}
