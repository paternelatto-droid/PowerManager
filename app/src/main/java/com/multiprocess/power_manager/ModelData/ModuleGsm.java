package com.multiprocess.power_manager.ModelData;

public class ModuleGsm {

    private Integer idMod;
    private String nomMod;
    private String numeroPuce;
    private String numSerie;
    private boolean showMenu;
    private int maxCom;
    private int typeTraitement;

    //getter and setter
    public Integer getIdMod() {
        return idMod;
    }

    public void setIdMod(Integer idMod) {
        this.idMod = idMod;
    }

    public int getTypeTraitement() {
        return typeTraitement;
    }

    public void setTypeTraitement(int typeTraitement) {
        this.typeTraitement = typeTraitement;
    }

    public String getNomMod() {
        return nomMod;
    }

    public void setNomMod(String nomMod) {
        this.nomMod = nomMod;
    }

    public String getNumero() {
        return numeroPuce;
    }

    public void setNumero(String numero) {
        this.numeroPuce = numero;
    }

    public String getNumSerie() {
        return numSerie;
    }

    public void setNumSerie(String numSerie) {
        this.numSerie = numSerie;
    }

    public boolean isShowMenu() {
        return showMenu;
    }

    public void setShowMenu(boolean showMenu) {
        this.showMenu = showMenu;
    }

    public String getNumeroPuce() {
        return numeroPuce;
    }

    public void setNumeroPuce(String numeroPuce) {
        this.numeroPuce = numeroPuce;
    }

    public int getMaxCom() {
        return maxCom;
    }

    public void setMaxCom(int maxCom) {
        this.maxCom = maxCom;
    }
}
