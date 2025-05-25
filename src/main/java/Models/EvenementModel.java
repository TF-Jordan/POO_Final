package Models;



import Exeptions.CapaciteMaxAtteinteException;
import Persistence.Classes.load.LoadEvenements;
import Persistence.Classes.save.SaveEvenement;
import Services.GestionEvenement.GestionEvenement;
import Services.Notification.EmailNotificationService;
import Utils.MatriculeGenerator;
import lombok.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
@Data
@AllArgsConstructor
@NoArgsConstructor
public abstract class EvenementModel {
    @Setter(AccessLevel.NONE)
    protected String id=MatriculeGenerator.getInstance().genererMatricule();
    protected String nom;
    protected LocalDate date;
    protected String lieu;
    protected boolean estAnnule=false;
    protected int CapaciteMax;
    protected List<ParticipantModel> participansInscrits;

    public abstract String getType();

    public void annuler() {
        String sujet = "Annulation de l'événement : " + nom;
        String message = String.format(
                "Bonjour,\n\nNous vous informons que l'événement \"%s\" prévu le %s à %s a été annulé.\n\nNous vous prions de nous excuser pour ce désagrément.\n\nCordialement,\nL'équipe organisatrice.",
                nom,
                date.toString(),
                lieu
        );
        GestionEvenement.getInstance().notifierObservateurs(this,message,sujet);
    }


    public void afficherDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n╔══════════════════════════════════════════════╗\n");
        sb.append("║           DÉTAILS DE L'ÉVÉNEMENT             ║\n");
        sb.append("╚══════════════════════════════════════════════╝\n");
        sb.append(String.format("📌 ID           : %s\n", id));
        sb.append(String.format("📄 Nom          : %s\n", nom));
        sb.append(String.format("📅 Date         : %s\n", date));
        sb.append(String.format("📍 Lieu         : %s\n", lieu));
        sb.append(String.format("✅ Inscrits     : %d\n", participansInscrits.size()));
        sb.append(String.format("👥 Capacité max : %d participants\n", CapaciteMax));
        System.out.println(sb.toString());
    }

    public boolean ajouterParticipant(ParticipantModel p) throws CapaciteMaxAtteinteException {
        if(getParticipansInscrits().size()>=CapaciteMax){
            throw new CapaciteMaxAtteinteException("Capacité maximale atteinte.");
        }else{
            participansInscrits.add(p);
            CapaciteMax++;
            return true;
        }

    }
}
