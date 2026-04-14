package com.multiprocess.power_manager.ModelData;

import java.io.Serializable;

public class Chambre  implements Serializable {


    public Chambre() {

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
    private String estChambre;

    private String synOn;
    private String synOff;
    private String synOnn;
    private String synOfff;
    int typeTraitement;
    public int getTypeTraitement() {
        return typeTraitement;
    }

    public void setTypeTraitement(int typeTraitement) {
        this.typeTraitement = typeTraitement;
    }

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

    public String getSynOnn() {
        return synOnn;
    }

    public void setSynOnn(String synOnn) {
        this.synOnn = synOnn;
    }

    public String getSynOfff() {
        return synOfff;
    }

    public void setSynOfff(String synOfff) {
        this.synOfff = synOfff;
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


    public Chambre(Chambre o) {
        this.idCh = o.idCh;
        this.nomCh = o.nomCh;
        this.description = o.description;
        this.idMod = o.idMod;
        this.idSyntaxe = o.idSyntaxe;
        this.etat = o.etat;
        this.nomMod = o.nomMod;
        this.numeroPuce = o.numeroPuce;
        this.numSerie = o.numSerie;
        this.reponseOn = o.reponseOn;
        this.reponseOff = o.reponseOff;
        this.cmdCHECK = o.cmdCHECK;
        this.cmdON = o.cmdON;
        this.cmdOFF = o.cmdOFF;
        this.dateLastUpdate = o.dateLastUpdate;
        this.dateStatusChange = o.dateStatusChange;
        this.idEquip = o.idEquip;
        this.idChParent = o.idChParent;
        this.libelle = o.libelle;
        this.imgLogo = o.imgLogo;
        this.descriptionEquip = o.descriptionEquip;
        this.estChambre = o.estChambre;
    }
}
