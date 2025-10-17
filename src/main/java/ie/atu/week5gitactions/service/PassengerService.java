package ie.atu.week5gitactions.service;


import ie.atu.week5gitactions.model.Passenger;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PassengerService {
    private final List<Passenger> store = new ArrayList<>();

    public List<Passenger> findAll(){
        return new ArrayList<>(store); //defensive copy
    }

    public Optional<Passenger> findById(String id){
        for (Passenger p : store) {
            if (p.getPassengerId().equals(id)){
                return Optional.of(p);
            }
        }
        return Optional.empty();
    }

    public Passenger create(Passenger p){
        if (findById(p.getPassengerId()).isPresent()){
            throw new IllegalArgumentException("Passenger already exists");
        }
        store.add(p);
        return p;
    }

    public boolean delete(String id) {
        for (Passenger p : store) {
            if (p.getPassengerId().equals(id)) {
                store.remove(p);
                break;
            }
        }
    }

    public Optional<Passenger> update(String id, Passenger updatedPassenger) {
        for (int i = 0; i < store.size(); i++) {
            Passenger current = store.get(i);
            if (current.getPassengerId().equals(id)) {
                updatedPassenger.setPassengerId(id);
                store.set(i, updatedPassenger);
                return Optional.of(updatedPassenger);
            }
        }
        return Optional.empty();
    }
}
