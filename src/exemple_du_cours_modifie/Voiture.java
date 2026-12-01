package exemple_du_cours_modifie;

import java.util.ArrayList;
//import java.util.ArrayList;
import java.util.List;

// Product: Voiture
class Voiture {
    private String moteur;
    private List<String> roues = new ArrayList<>();
    private String type;

    public void setMoteur(String moteur) { this.moteur = moteur; }
    public void ajouterRoue(String roue) { roues.add(roue); }
    public void setType(String type) { this.type = type; }

    @Override
    public String toString() {
        return "Voiture{" + 
               "moteur='" + moteur + '\'' + 
               ", roues=" + roues + 
               ", type='" + type + "'}";
    }
}

