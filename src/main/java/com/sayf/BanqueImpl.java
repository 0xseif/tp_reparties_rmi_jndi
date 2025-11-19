package com.sayf;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class BanqueImpl extends UnicastRemoteObject implements Banque {
    private double solde;

    public BanqueImpl(double soldeInitial) throws RemoteException {
        super();
        this.solde = soldeInitial;
    }

    @Override
    public synchronized double consulterSolde() throws RemoteException {
        return solde;
    }

    @Override
    public synchronized void deposer(double montant) throws RemoteException {
        if (montant <= 0) {
            throw new RemoteException("Le montant doit être positif");
        }
        solde += montant;
    }

    @Override
    public synchronized void retirer(double montant) throws RemoteException {
        if (montant <= 0) {
            throw new RemoteException("Le montant doit être positif");
        }
        if (montant > solde) {
            throw new RemoteException("Solde insuffisant");
        }
        solde -= montant;
    }
}
