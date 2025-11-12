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
        for (Passenger p : store) { //for each instance of passenger in store
            if (p.getPassengerId().equals(id)) { //if the id matches a passenger
                store.remove(p); //remove passenger
                return true; //return true if passenger is deleted
            }
        }
        return false; //if passenger id doesn't exist, return false; failed deletion
    }

    public Optional<Passenger> update(String id, String newEmail) {
        for (int i = 0; i < store.size(); i++) { //search through the whole array
            if (store.get(i).getPassengerId().equals(id)) {//for each passenger at index i, check if ids match
                Passenger p = store.get(i); //get the object back
                p.setEmail(newEmail); //set the new email using setter
                store.set(i, p);//update the list at i with modified object
                return Optional.of(p); //return updated passenger
            }
        }
        throw new IllegalArgumentException("ID does not exist");//return IAE if id is not found
    }
}
