package Persistence.Interfaces;

import Exeptions.EvenementDejaExistantException;
import Exeptions.ParticipantDejaExistantException;
import Models.EvenementModel;
import Models.Intervenant;
import Models.ParticipantModel;

import java.io.IOException;

public interface Serialisation {
    public void  save(Object obj) throws IOException, ParticipantDejaExistantException, EvenementDejaExistantException;
}
