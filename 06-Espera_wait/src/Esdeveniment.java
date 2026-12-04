import java.util.ArrayList;
import java.util.List;

public class Esdeveniment {
    private List<Assistent> llistaAssistents = new ArrayList<>();
    private int placesDisponibles;
    private int numMaximPlaces;

    public Esdeveniment(int numMaximPlaces) {
        this.numMaximPlaces = numMaximPlaces;
        placesDisponibles = numMaximPlaces;
    }

    public void ferReserva(Assistent assistent) {
        if (llistaAssistents.size() < numMaximPlaces) { 
            llistaAssistents.add(assistent);
            placesDisponibles--;
        }
    }

    public void cancelarReserva(Assistent assistent) {
        if (llistaAssistents.contains(assistent)) { 
            llistaAssistents.remove(assistent);
            placesDisponibles++;
        }
    }

}
