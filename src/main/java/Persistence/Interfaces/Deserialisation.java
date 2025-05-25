package Persistence.Interfaces;

import Models.EvenementModel;
import Models.Intervenant;
import Models.ParticipantModel;

import java.util.List;
import java.util.Objects;

public interface Deserialisation<T> {
    public List<T> load();
}
