package Persistence.Classes.save;

import Exeptions.EvenementDejaExistantException;
import Models.EvenementModel;
import Persistence.Interfaces.Serialisation;
import Utils.MatriculeGenerator;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import org.springframework.stereotype.Service;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@Data
public class SaveEvenement implements Serialisation {
  private static SaveEvenement instance;
  private  ObjectMapper mapper;
  private  final File fichier=new File("data/Evenements.json");
  @Override
  public void save(Object obj) throws IOException, EvenementDejaExistantException {
    EvenementModel evt= (EvenementModel) obj;

    //lecture des données existante
    List<EvenementModel> evenements;
    if(fichier.exists()&&fichier.length() !=0){
      evenements=mapper.readValue(fichier, new TypeReference<List<EvenementModel>>() {});
    }else{
      evenements=new ArrayList<>();
    }

    //ajout du nouvel element
    if(evenements.contains(evt)){
        throw new EvenementDejaExistantException("Cet evenement existe deja");
    }else{
      evenements.add(evt);
    }
    mapper.writeValue(fichier,evenements);
  }

  public static synchronized SaveEvenement getInstance() {
    if (instance == null) {
      instance = new SaveEvenement();
    }
    return instance;
  }

}
