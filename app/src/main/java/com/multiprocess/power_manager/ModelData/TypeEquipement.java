package com.multiprocess.power_manager.ModelData;

public class TypeEquipement {
    private Integer idEquip;
    private String libelle;
    private String description;
    private String imgLogo;
    private String estChambre;

    public Integer getIdEquip() {
        return this.idEquip;
    }

    public void setIdEquip(Integer idEquip) {
        this.idEquip = idEquip;
    }

    public String getLibelle() {
        return this.libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImgLogo() {
        return this.imgLogo;
    }

    public void setImgLogo(String imgLogo) {
        this.imgLogo = imgLogo;
    }

    public String getEstChambre() {
        return this.estChambre;
    }

    public void setEstChambre(String estChambre) {
        this.estChambre = estChambre;
    }
}
