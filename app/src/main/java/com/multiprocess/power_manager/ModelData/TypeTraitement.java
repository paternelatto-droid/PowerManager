package com.multiprocess.power_manager.ModelData;

public class TypeTraitement {

    private Integer idTypeTraitement;
    private String libelleTypeTraitement;

    public TypeTraitement(int i, String s) {
        idTypeTraitement = i;
        libelleTypeTraitement = s;
    }

    public Integer getIdTypeTraitement() {
        return idTypeTraitement;
    }

    public void setIdTypeTraitement(Integer idTypeTraitement) {
        this.idTypeTraitement = idTypeTraitement;
    }

    public String getLibelleTypeTraitement() {
        return libelleTypeTraitement;
    }

    public void setLibelleTypeTraitement(String libelleTypeTraitement) {
        this.libelleTypeTraitement = libelleTypeTraitement;
    }
}
