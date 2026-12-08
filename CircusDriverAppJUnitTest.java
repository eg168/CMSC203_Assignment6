import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    //testAddBird() 
    //Student Code
    void testAddBird() {
    	 Bird bird = new Bird("Mark", 1, "Songbird", "Blue");
    	 circus.addAnimal(bird);
    	 List<Animal> animals = circus.getAnimals();
    	 assertEquals(1, animals.size());
    	 assertTrue(animals.get(0) instanceof Bird);
    	 assertEquals("Mark", animals.get(0).getName());
    }
   
    @Test
    //testDisplayAnimals() 
    //Student Code
    void testDisplayAnimals() {
    	Lion lion = new Lion("James", 7, "Northern Lion", "Brown");
    	Horse horse = new Horse("Don", 5, "Ponies", "White");
    	circus.addAnimal(lion);
    	circus.addAnimal(horse);
    	assertTrue(circus.getAnimals().get(0).toString().contains("James"));
    	
    }

    @Test
    //testSortAnimalsByAge() 
    //Student Code
    void testSortAnimalsByAge() {
    	Lion lion = new Lion("James", 7, "Northern Lion", "Brown");
    	Horse horse = new Horse("Don", 5, "Ponies", "White");
    	Bird bird = new Bird("Mark", 1, "Songbird", "Blue");
    	circus.addAnimal(lion);
    	circus.addAnimal(horse);
   	 	circus.addAnimal(bird);
   		circus.sortAnimalsByAge();
   		List<Animal> animals = circus.getAnimals();
   		assertEquals(1, animals.get(0).getAge());
   		assertEquals(5, animals.get(1).getAge());
   		assertEquals(7, animals.get(2).getAge());
   	 		 
    }

    @Test
    //testSortAnimalsByName()
    //Student Code
    void testSortAnimalsByName() {
    	Lion lion = new Lion("James", 7, "Northern Lion", "Brown");
    	Horse horse = new Horse("Don", 5, "Ponies", "White");
    	Bird bird = new Bird("Mark", 1, "Songbird", "Blue");
    	circus.addAnimal(lion);
    	circus.addAnimal(horse);
   	 	circus.addAnimal(bird);
   		circus.sortAnimalsByName();
   		List<Animal> animals = circus.getAnimals();
   		assertEquals("Don", animals.get(0).getName());
   		assertEquals("James", animals.get(1).getName());
   		assertEquals("Mark", animals.get(2).getName());
    }

    @Test
    //testSearchAnimalByName() 
    //Student Code
    void testSearchAnimalByName() {
    	Lion lion = new Lion("James", 7, "Northern Lion", "Brown");
    	circus.addAnimal(lion);
    	assertEquals(lion, circus.searchAnimalByName("James"));

    }

     @Test
    //testAddAndDisplayTickets() 
    //Student Code
    void testAddAndDisplayTickets() {
         double basePrice = 5;
         int numberOfTickets = 3;
         double seatMultiplier = 2.0, seatDiscount = 0.05, customerDiscount = 0.10, dayDiscount = 0.10;
         
         
         
         double total = (basePrice * seatMultiplier * (1 - seatDiscount) * (1 - customerDiscount) * (1 - dayDiscount)) * numberOfTickets;
         assertEquals(23.085, total, 0.001);
     }

}
;


