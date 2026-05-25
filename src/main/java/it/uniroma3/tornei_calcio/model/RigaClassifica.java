package it.uniroma3.tornei_calcio.model;

public class RigaClassifica {
    private Squadra squadra;
    private int partiteGiocate;
    private int punti;
    private int vittorie;
    private int pareggi;
    private int perse;
    private int goalFatti;
    private int goalSubiti;

    public RigaClassifica(Squadra squadra){
        this.squadra = squadra;
    }

    public void aggiungiRisultato(int goalFatti, int goalSubiti) {
        this.goalFatti += goalFatti;
        this.goalSubiti += goalSubiti;
        if (goalFatti > goalSubiti) { vittorie++; punti += 3; }
        else if (goalFatti == goalSubiti) { pareggi++; punti += 1; }
        else { perse++; }
    }

    public Squadra getSquadra() {
        return squadra;
    }
    public void setSquadra(Squadra squadra) {
        this.squadra = squadra;
    }
    public int getVittorie() {
        return vittorie;
    }
    public void setVittorie(int vittorie) {
        this.vittorie = vittorie;
    }
    public int getPareggi() {
        return pareggi;
    }
    public void setPareggi(int pareggi) {
        this.pareggi = pareggi;
    }
    public int getPerse() {
        return perse;
    }
    public void setPerse(int perse) {
        this.perse = perse;
    }
    public int getGoalFatti() {
        return goalFatti;
    }
    public void setGoalFatti(int goalFatti) {
        this.goalFatti = goalFatti;
    }
    public int getGoalSubiti() {
        return goalSubiti;
    }
    public int getPartiteGiocate() {
        return partiteGiocate;
    }

    public void setPartiteGiocate(int partiteGiocate) {
        this.partiteGiocate = partiteGiocate;
    }

    public int getPunti() {
        return punti;
    }

    public void setPunti(int punti) {
        this.punti = punti;
    }

    public void setGoalSubiti(int goalSubiti) {
        this.goalSubiti = goalSubiti;
    }
}
