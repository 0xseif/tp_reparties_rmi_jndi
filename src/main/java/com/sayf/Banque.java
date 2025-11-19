package com.sayf;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Banque extends Remote {
    double consulterSolde() throws RemoteException;
    void deposer(double montant) throws RemoteException;
    void retirer(double montant) throws RemoteException;
}
