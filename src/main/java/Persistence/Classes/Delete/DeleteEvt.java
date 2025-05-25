package Persistence.Classes.Delete;

import Exeptions.EvenementDejaExistantException;
import Models.EvenementModel;
import Persistence.Classes.save.SaveEvenement;
import Persistence.Interfaces.Deserialisation;
import Utils.MatriculeGenerator;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Data
public class DeleteEvt  {
    private static DeleteEvt instance;
    private ObjectMapper mapper;
    private final File fichier=new File("data/Evenements.json");

    public void delete(String id) {
        List<EvenementModel> ls=new ArrayList<>();
        try{
            if(fichier.exists()&&fichier.length()!=0){
                ls= mapper.readValue(fichier, new TypeReference<List<EvenementModel>>() {});
                ls.remove(id);
                for(EvenementModel e:ls){
                    SaveEvenement.getInstance().save(e);
                }
            }
        }catch (IOException | EvenementDejaExistantException e){
            System.err.println("Erreur lors du chargement des evenement: "+e.getMessage());
            e.printStackTrace();
        }
    }

    public static synchronized DeleteEvt getInstance() {
        if (instance == null) {
            instance = new DeleteEvt();
        }
        return instance;
    }

}
