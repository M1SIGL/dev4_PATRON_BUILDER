package exemple_du_cours_modifie;

public class Client {

    public static void main(String[] args) {
        VoitureBuilder builder = new VoitureElectriqueBuilder();
        Mecanicien mecanicien = new Mecanicien();
        mecanicien.setBuilder(builder);
        Voiture voiture = mecanicien.assemblerVoiture();
        System.out.println(voiture.toString());
    }

}
