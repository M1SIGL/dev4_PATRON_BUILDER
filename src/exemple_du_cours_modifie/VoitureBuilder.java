package exemple_du_cours_modifie;

// Builder: Interface pour la construction de voiture
interface VoitureBuilder {
    void ajouterMoteur(String moteur);
    void ajouterRoue(String roue);
    void setType(String type);
    Voiture obtenirVoiture();
}
