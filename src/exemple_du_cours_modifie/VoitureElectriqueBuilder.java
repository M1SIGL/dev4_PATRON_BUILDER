package exemple_du_cours_modifie;

// ConcreteBuilder: Fabricant d'une voiture électrique
class VoitureElectriqueBuilder implements VoitureBuilder {
    private Voiture voiture;

    public VoitureElectriqueBuilder() {
        voiture = new Voiture();
    }

    @Override
    public void ajouterMoteur(String moteur) { voiture.setMoteur(moteur); }
    @Override
    public void ajouterRoue(String roue) { voiture.ajouterRoue(roue); }
    @Override
    public void setType(String type) { voiture.setType(type); }
    @Override
    public Voiture obtenirVoiture() {
        Voiture resultat = voiture;
        voiture = null; // Réinitialisation pour éviter les réutilisations
        return resultat;
    }
}

