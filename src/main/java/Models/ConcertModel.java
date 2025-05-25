package Models;

import Exeptions.CapaciteMaxAtteinteException;
import Persistence.Classes.load.LoadEvenements;
import Persistence.Classes.save.SaveEvenement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Service
public class ConcertModel extends EvenementModel{
    private String artiste;
    private String genreMusical;
    private SaveEvenement saver;
    private LoadEvenements loader;

    @Override
    public String getType() {
        return "concert";
    }

    @Override
    public void afficherDetails() {
        StringBuilder sb = new StringBuilder();
        super.afficherDetails();

        sb.append("Type         : Concert\n");
        sb.append(String.format("Artiste      : %s\n", artiste));
        sb.append(String.format("Genre        : %s\n", genreMusical));

        System.out.println(sb.toString());
    }



}
