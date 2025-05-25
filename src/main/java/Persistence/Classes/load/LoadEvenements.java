package Persistence.Classes.load;

import Models.EvenementModel;
import Persistence.Interfaces.Deserialisation;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Data
@Service
public class LoadEvenements implements Deserialisation<EvenementModel>{
    private LoadEvenements instance;
    private ObjectMapper mapper;
    private File fichier=new File("data/Evenements.json");

    @Override
    public List<EvenementModel> load() {
        List<EvenementModel> ls=new ArrayList<>();
        try{
            if(fichier.exists()&&fichier.length()!=0){
                ls= mapper.readValue(fichier, new TypeReference<List<EvenementModel>>() {});
            }
        }catch (IOException e){
            System.err.println("Erreur lors du chargement des evenement: "+e.getMessage());
            e.printStackTrace();
        }
        return ls;
    }
}
