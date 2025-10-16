package ie.atu.week5gitactions.service;

import ie.atu.week5gitactions.model.Passenger;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertTrue;

class PassengerServiceTest {
     private PassengerService service;

     @BeforeEach
    void setup() {
         service = new PassengerService(); //create new service
     }

     @Test
    void createThenFindById(){
         Passenger p = Passenger.builder()
                 .passengerId("P1")
                 .name("Paul")
                 .email("paul@atu.ie")
                 .build();

         service.create(p);

         Optional<Passenger> found = service.findById("P1");
         assertTrue(found.isPresent());
         assertEquals("Paul", found.get().getName());
     }

     @Test
    void duplicateIdThrows(){
         service.create(Passenger.builder()
                 .passengerId("P2")
                 .name("Bob")
                 .email("b@atu.ie")
                 .build());

         assertThrows(IllegalArgumentException.class, () -> service.create(Passenger.builder()
                 .passengerId("P2")
                 .name("Bobby")
                 .email("bob@ex.com)")
                 .build()));
     }
}
