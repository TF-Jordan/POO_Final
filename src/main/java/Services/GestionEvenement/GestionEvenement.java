package Services.GestionEvenement;


import Exeptions.EvenementDejaExistantException;
import Exeptions.EvenementNonExistant;
import Models.EvenementModel;

import Models.ParticipantModel;
import Persistence.Classes.Delete.DeleteEvt;
import Persistence.Classes.save.SaveEvenement;
import Services.Notification.EmailNotificationService;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Map;

@Service
@Data
public class GestionEvenement {  //singleton
    private static GestionEvenement instance;
    private Map<String,EvenementModel> evenements;

    public  void ajouterEvenement(EvenementModel evt) throws EvenementDejaExistantException, IOException {
        if(evenements.containsKey(evt.getId())){
            throw new EvenementDejaExistantException("L'evenement existe déja !");
        }else {
            evenements.put(evt.getId(),evt);
            SaveEvenement.getInstance().save(evt);
        }
    }

    public  void supprimerEvenement(String id) throws EvenementNonExistant {
        if(!(evenements.keySet().contains(id))) {
            throw new EvenementNonExistant("Cet evenement n'existe pas !");
        }else{
            evenements.remove(id);
            DeleteEvt.getInstance().delete(id);
        }
    }

    public  EvenementModel rechercherEvtParNom(String nom){
        return evenements.values().stream()
                .filter(e->e.getNom().equalsIgnoreCase(nom))
                .findFirst()
                .orElse(null);
    }

    public static synchronized GestionEvenement getInstance() {
        if (instance == null) {
            instance = new GestionEvenement();
        }
        return instance;
    }

    public void notifierObservateurs(EvenementModel evt,String message, String sujet) {
        for (ParticipantModel p : evt.getParticipansInscrits()) {
            try {
                new EmailNotificationService().envoyerEmail(p.getEmail(), sujet, message);
            } catch (Exception e) {
                System.err.println("Erreur envoi mail à " + p.getEmail() + " : " + e.getMessage());
            }
        }
    }


}
