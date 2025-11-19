package com.sayf;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServeurBanque {
    public static void main(String[] args) {
        try {
            Banque banque = new BanqueImpl(1000.0);
            
            Registry registry = LocateRegistry.createRegistry(1099);
            
            Naming.rebind("rmi://localhost:1099/banqueService", banque);
            
            System.out.println("Serveur Banque prêt...");
        } catch (Exception e) {
            System.err.println("Erreur du serveur : " + e.toString());
            e.printStackTrace();
        }
    }
}
