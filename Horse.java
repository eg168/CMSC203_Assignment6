import java.util.Objects;

public class Horse implements Animal {
	
	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;
    
    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
        //Student Code
    public void move() {
    	System.out.println("The Horse is running");
    }
	
    @Override
	//makeSound()
        //Student Code
    public void makeSound() {
    	System.out.println("Neigh");
    }

    @Override
	//getName()
        //Student Code
    public String getName() {
    	return name;
    }

    @Override
	//getAge()
        //Student Code
    public int getAge() {
    	return age;
    }
  
    @Override
	//equals()
	// Check for reference equality
	// Check for null or different class
	// Compare fields for logical equality	 
        //Student Code
    public boolean equals(Object animal) {
    	if(this.toString().equals(animal.toString())) {
    		return true;
    	}
    	if(animal == null || this.getClass() != animal.getClass()) {
    		return false;
    	}
    	
    	Horse otherAnimal = (Horse) animal;
    	return Objects.equals(this.name, otherAnimal.name) && age == otherAnimal.age && Objects.equals(species, otherAnimal.species) && Objects.equals(color, otherAnimal.color);
    	
    }
    

    @Override
	//toString()
        //Student Code
    public String toString() {
    	return String.format("Name: " + name + "\nAge: " + age + "\nSpecies: " + species + "\nColor: " + color);
    }
 
}
