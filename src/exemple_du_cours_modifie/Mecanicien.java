package exemple_du_cours_modifie;

public // Director: Classe qui assemble la voiture
class Mecanicien {
    private VoitureBuilder builder;

    public void setBuilder(VoitureBuilder builder) { this.builder = builder; }

    public Voiture assemblerVoiture() {
        builder.ajouterMoteur("Électrique");
        builder.ajouterRoue("Roue 1");
        builder.ajouterRoue("Roue 2");
        builder.setType("Voiture électrique");
        return builder.obtenirVoiture();
    }
}

