package com.multiprocess.power_manager.ModelData;

public class JournalAction {

    private Integer idJournalAction;
    private String dateExecution;
    private String utilisateur;
    private String numCelExp;
    private String numCelDest;
    private String modelTelephone;
    private String syntaxeExecute;
    private String description;

    //getter and setter


    public Integer getIdJournalAction() {
        return idJournalAction;
    }

    public void setIdJournalAction(Integer idJournalAction) {
        this.idJournalAction = idJournalAction;
    }

    public String getDateExecution() {
        return dateExecution;
    }

    public void setDateExecution(String dateExecution) {
        this.dateExecution = dateExecution;
    }

    public String getUtilisateur() {
        return utilisateur;
    }

    public void setUtilisateur(String utilisateur) {
        this.utilisateur = utilisateur;
    }

    public String getNumCelExp() {
        return numCelExp;
    }

    public void setNumCelExp(String numCelExp) {
        this.numCelExp = numCelExp;
    }

    public String getNumCelDest() {
        return numCelDest;
    }

    public void setNumCelDest(String numCelDest) {
        this.numCelDest = numCelDest;
    }

    public String getModelTelephone() {
        return modelTelephone;
    }

    public void setModelTelephone(String modelTelephone) {
        this.modelTelephone = modelTelephone;
    }

    public String getSyntaxeExecute() {
        return syntaxeExecute;
    }

    public void setSyntaxeExecute(String syntaxeExecute) {
        this.syntaxeExecute = syntaxeExecute;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
