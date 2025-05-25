package Utils;

import lombok.Data;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;


public class MatriculeGenerator {
    private static final Map<String, Integer> compteurParDate = new HashMap<>();
    private  static MatriculeGenerator instance;

    public  String genererMatricule() {
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        int compteur = compteurParDate.getOrDefault(date, 0) + 1;
        compteurParDate.put(date, compteur);

        return String.format("EVT-%s-%03d", date, compteur);
    }
    public static synchronized MatriculeGenerator getInstance() {
        if (instance == null) {
            instance = new MatriculeGenerator();
        }
        return instance;
    }
}

