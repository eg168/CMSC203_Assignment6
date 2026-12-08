import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;


    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();

    }

    // Add building
    // Student Code
    public void addBuilding(Building building) {
    	buildings.add(building);
    }
    


    // Display building
    // Student Code
    public void displayAllBuildings() {
    	for(Building build : buildings) {
    		System.out.println(build + " ");
    	}
    }

    // Add person
    // Student Code
    public void addPerson(Person person) {
    	persons.add(person);
    }

    // Display person
    // Student Code
    public void displayAllPersons() {
    	for(Person person : persons) {
    		System.out.println(person + " ");
    	}
    }

    // Add animal
    // Student Code
    public void addAnimal(Animal animal) {
    	animals.add(animal);
    	
    }

    // Display animal using toString() method
    // Student Code
    public void displayAllAnimals() {
    	for(Animal animal : animals) {
    		System.out.println(animal.toString() + " ");
    	}
    }

    // Selection sort to sort animals by age
    // Student Code
    public void sortAnimalsByAge() {
    	for(int i = 0; i < animals.size() - 1; i++) {
    		int swap = i;
    		for(int w = i + 1; w < animals.size(); w++) {
    			if(animals.get(w).getAge() < animals.get(swap).getAge()) {
    				swap = w;
    			}
    		}
    		Animal animal = animals.get(i);
    		animals.set(i, animals.get(swap));
    		animals.set(swap, animal);
    	}
    }
    
    

    // Selection sort to sort animals by name
    // Student Code
    public void sortAnimalsByName() {
    	for(int i = 0; i < animals.size() - 1; i++) {
    		int swap = i;
    		for(int w = i + 1; w < animals.size(); w++) {
    			if(animals.get(w).getName().compareTo(animals.get(swap).getName()) < 0) {
    				swap = w;
    			}
    		}
    		Animal animal = animals.get(i);
    		animals.set(i, animals.get(swap));
    		animals.set(swap, animal);
    	}
    }
    
    

    // Search for an animal by name
    // Student Code
    public Animal searchAnimalByName(String name) {
    	for(Animal animal : animals) {
    		if(animal.getName().equals(name)) {
    			System.out.println("Found " + name);
    			return animal;
    		}
    	}
    	System.out.println("Not found");
		return null;
    }
    
    
    public List<Animal> getAnimals() {
    	return animals;
    }
    

}
