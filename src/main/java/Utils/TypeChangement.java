package Utils;



public enum TypeChangement {
    ANNULATION("Événement annulé"),
    MODIFICATION_DATE("Date modifiée"),
    MODIFICATION_LIEU("Lieu modifié"),
    MODIFICATION_CAPACITE("Capacité modifiée"),
    NOUVEAU_PARTICIPANT("Nouveau participant inscrit"),
    PARTICIPANT_DESINSCRIT("Participant désinscrit"),
    MODIFICATION_THEME("Thème modifié"),
    MODIFICATION_ARTISTE("Artiste modifié");

    private final String description;

    TypeChangement(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}