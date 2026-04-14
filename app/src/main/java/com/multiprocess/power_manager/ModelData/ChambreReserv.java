package com.multiprocess.power_manager.ModelData;

import java.io.Serializable;

public class ChambreReserv implements Serializable {


    public ChambreReserv() {

    }
    public static final int LayoutOne = 0;
    public static final int LayoutTwo = 1;

    private Integer idCh;
    private String nomCh;
    private String description;
    private Integer idMod;
    private String idSyntaxe;
    private String etat;

    private String nomMod;
    private String numeroPuce;
    private String numSerie;
    private String reponseOn;
    private String reponseOff;
    private String cmdCHECK;
    private String cmdON;
    private String cmdOFF;
    private String dateLastUpdate;
    private String dateStatusChange;

    private int idEquip;
    private int idChParent;
    private String libelle;
    private String imgLogo;
    private String descriptionEquip;

    private String estChambre = null;


    private Integer idReserv;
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
    private String synOn;
    private String synOff;
    private String reponseOnn;
    private String reponseOfff;

    int maxCom;
    int typeTraitement;

    public String getSynOn() {
        return synOn;
    }

    public void setSynOn(String synOn) {
        this.synOn = synOn;
    }

    public String getSynOff() {
        return synOff;
    }

    public void setSynOff(String synOff) {
        this.synOff = synOff;
    }

    public String getReponseOnn() {
        return reponseOnn;
    }

    public void setReponseOnn(String reponseOnn) {
        this.reponseOnn = reponseOnn;
    }

    public String getReponseOfff() {
        return reponseOfff;
    }

    public void setReponseOfff(String reponseOfff) {
        this.reponseOfff = reponseOfff;
    }

    public int getMaxCom() {
        return maxCom;
    }

    public void setMaxCom(int maxCom) {
        this.maxCom = maxCom;
    }

    public int getTypeTraitement() {
        return typeTraitement;
    }

    public void setTypeTraitement(int typeTraitement) {
        this.typeTraitement = typeTraitement;
    }


    public Integer getIdReserv() {
        return idReserv;
    }

    public void setIdReserv(Integer idReserv) {
        this.idReserv = idReserv;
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

    // setter and getter
    public Integer getIdCh() {
        return idCh;
    }

    public void setIdCh(Integer idCh) {
        this.idCh = idCh;
    }

    public String getNomCh() {
        return nomCh;
    }

    public void setNomCh(String nomCh) {
        this.nomCh = nomCh;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getIdMod() {
        return idMod;
    }

    public void setIdMod(Integer idMod) {
        this.idMod = idMod;
    }

    public String getIdSyntaxe() {
        return idSyntaxe;
    }

    public void setIdSyntaxe(String idSyntaxe) {
        this.idSyntaxe = idSyntaxe;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public String getNomMod() {
        return nomMod;
    }

    public void setNomMod(String nomMod) {
        this.nomMod = nomMod;
    }

    public String getNumeroPuce() {
        return numeroPuce;
    }

    public void setNumeroPuce(String numeroPuce) {
        this.numeroPuce = numeroPuce;
    }

    public String getNumSerie() {
        return numSerie;
    }

    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }

    public String getReponseOn() {
        return reponseOn;
    }

    public void setReponseOn(String reponseOn) {
        this.reponseOn = reponseOn;
    }

    public String getReponseOff() {
        return reponseOff;
    }

    public void setReponseOff(String reponseOff) {
        this.reponseOff = reponseOff;
    }

    public String getCmdCHECK() {
        return cmdCHECK;
    }

    public void setCmdCHECK(String cmdCHECK) {
        this.cmdCHECK = cmdCHECK;
    }

    public String getCmdON() {
        return cmdON;
    }

    public void setCmdON(String cmdON) {
        this.cmdON = cmdON;
    }

    public String getCmdOFF() {
        return cmdOFF;
    }

    public void setCmdOFF(String cmdOFF) {
        this.cmdOFF = cmdOFF;
    }

    public String getDateLastUpdate() {
        return dateLastUpdate;
    }

    public void setDateLastUpdate(String dateLastUpdate) {
        this.dateLastUpdate = dateLastUpdate;
    }

    public String getDateStatusChange() {
        return dateStatusChange;
    }

    public void setDateStatusChange(String dateStatusChange) {
        this.dateStatusChange = dateStatusChange;
    }

    public int getIdEquip() {
        return idEquip;
    }

    public void setIdEquip(int idEquip) {
        this.idEquip = idEquip;
    }

    public int getIdChParent() {
        return idChParent;
    }

    public void setIdChParent(int idChParent) {
        this.idChParent = idChParent;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getImgLogo() {
        return imgLogo;
    }

    public void setImgLogo(String imgLogo) {
        this.imgLogo = imgLogo;
    }

    public String getDescriptionEquip() {
        return descriptionEquip;
    }

    public void setDescriptionEquip(String descriptionEquip) {
        this.descriptionEquip = descriptionEquip;
    }

    public String getEstChambre() {
        return estChambre;
    }

    public void setEstChambre(String estChambre) {
        this.estChambre = estChambre;
    }

}
