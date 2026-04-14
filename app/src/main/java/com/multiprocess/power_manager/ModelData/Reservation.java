package com.multiprocess.power_manager.ModelData;

import java.io.Serializable;

public class Reservation implements Serializable {

    public Reservation() {
    }

    public Reservation(Reservation oRes) {
        this.idReserv = oRes.idReserv;
        this.idCh = oRes.idCh;
        this.idClient = oRes.idClient;
        DateEntree = oRes.DateEntree;
        DateSortie = oRes.DateSortie;
        this.etatReser = oRes.etatReser;
        this.dateCreation = oRes.dateCreation;
        this.utilCrea = oRes.utilCrea;
        this.observation = oRes.observation;
        this.nomClient = oRes.nomClient;
        this.prenomClient = oRes.prenomClient;
        this.numCellulaire = oRes.numCellulaire;
        this.nomCh = oRes.nomCh;
        this.etat = oRes.etat;
    }

    private Integer idReserv;
    private Integer idCh;
    private Integer idClient;
    private String DateEntree;
    private String DateSortie;
    private String etatReser;
    private String dateCreation;
    private Integer utilCrea;
    private String observation;
    private String nomClient;
    private String prenomClient;
    private String numCellulaire;
    private String nomCh;

    public Integer getIdReserv() {
        return idReserv;
    }

    public void setIdReserv(Integer idReserv) {
        this.idReserv = idReserv;
    }

    public Integer getIdCh() {
        return idCh;
    }

    public void setIdCh(Integer idCh) {
        this.idCh = idCh;
    }

    public Integer getIdClient() {
        return idClient;
    }

    public void setIdClient(Integer idClient) {
        this.idClient = idClient;
    }

    public String getDateEntree() {
        return DateEntree;
    }

    public void setDateEntree(String dateEntree) {
        DateEntree = dateEntree;
    }

    public String getDateSortie() {
        return DateSortie;
    }

    public void setDateSortie(String dateSortie) {
        DateSortie = dateSortie;
    }

    public String getEtatReser() {
        return etatReser;
    }

    public void setEtatReser(String etatReser) {
        this.etatReser = etatReser;
    }

    public String getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Integer getUtilCrea() {
        return utilCrea;
    }

    public void setUtilCrea(Integer utilCrea) {
        this.utilCrea = utilCrea;
    }

    public String getObservation() {
        return observation;
    }

    public void setObservation(String observation) {
        this.observation = observation;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getPrenomClient() {
        return prenomClient;
    }

    public void setPrenomClient(String prenomClient) {
        this.prenomClient = prenomClient;
    }

    public String getNumCellulaire() {
        return numCellulaire;
    }

    public void setNumCellulaire(String numCellulaire) {
        this.numCellulaire = numCellulaire;
    }

    public String getNomCh() {
        return nomCh;
    }

    public void setNomCh(String nomCh) {
        this.nomCh = nomCh;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    private String etat;
}
