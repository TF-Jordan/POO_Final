package Models;

import Exeptions.CapaciteMaxAtteinteException;
import lombok.Data;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
public class ConferenceModel extends EvenementModel{
    private String theme;
    private List<Intervenant> intervenants;

    @Override
    public String getType() {
        return "conference";
    }


    @Override
    public void afficherDetails() {
        StringBuilder sb = new StringBuilder();
        super.afficherDetails();
        sb.append("Type         :Conférence\n");
        sb.append(String.format("Thème        : %s\n", theme));
        sb.append("🎙 Intervenants :\n");

        if (intervenants.isEmpty()) {
            sb.append("   - Aucun intervenant prévu.\n");
        } else {
            for (Intervenant i : intervenants) {
                sb.append(String.format("   - %s %s\n", i.getPrenom(), i.getNom()));
            }
        }

        System.out.println(sb.toString());
    }

}
