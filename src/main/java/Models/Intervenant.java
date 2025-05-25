package Models;

import lombok.Data;
import org.springframework.beans.propertyeditors.StringArrayPropertyEditor;

@Data
public class Intervenant {
    private String id;
    private String nom;
    private String prenom;
    private String email;
}
