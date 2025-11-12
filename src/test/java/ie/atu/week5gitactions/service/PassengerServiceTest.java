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

    @Test
    void delete(){
        service.create(new Passenger("P1", "Bob", "bob@atu.ie"));
        boolean response = service.delete("P1");
        assertTrue(response);
    }

    @Test
    void deleteFail(){
        boolean response = service.delete("P1");
        assertFalse(response);
    }

    @Test
    void updateEmailTest(){
        service.create(new Passenger("P1", "Bob", "bob@atu.ie"));
        Optional<Passenger> found = service.update("P1", "mikeG@atu.ie");
        assertTrue(found.isPresent());//make sure id is there
        assertEquals("mikeG@atu.ie",found.get().getEmail());
    }


    @Test
    void updateEmailTestFail(){
        service.create(new Passenger("P1", "Mike", "mike@atu.ie"));
        assertThrows(IllegalArgumentException.class, () ->
                service.update("P15", "mikeG@atu.ie"));//incorrect id to force fail
     }
}
