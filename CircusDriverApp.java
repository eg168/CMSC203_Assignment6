import java.util.InputMismatchException;
import java.util.Scanner;

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");
              
                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
			  // Student Code
                    	choice = validateInput(scanner);
                    	validInput = true;
                    } catch (CustomInputMismatchException e) {
                        // Student Code to print error message 
                    	scanner.nextLine();
                    	System.out.println("Error: Choose a number between 1 to 11.");
                    }
                }
   

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;                       
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
       
                } catch (Exception e) {
		            System.out.println("An unexpected error occurred: " + e.getMessage());
		            e.printStackTrace();
                } 
            
        }

        scanner.close();
    }

    
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
             // Student Code
        	return scanner.nextInt();
        } catch (InputMismatchException e) {
            // Student Code
            throw new CustomInputMismatchException("Invalid input."); // Student Code;
        }
    }
    
    // handleAddAnimal()
    // Student Code
    public static void handleAddAnimal(Circus circus, Scanner scanner) {
    	String animal, name, species, color;
    	int age;
    	
    	System.out.print("Enter animal type: ");
    	scanner.nextLine();
    	animal = scanner.nextLine();
    	
    	System.out.print("\nEnter name: ");
    	name = scanner.nextLine();
    	
    	System.out.print("\nEnter age: ");
    	age = scanner.nextInt();
    	scanner.nextLine();
    	
    	System.out.print("\nEnter species: ");
    	species = scanner.nextLine();
    	
    	System.out.print("\nEnter color: ");
    	color = scanner.nextLine();
    	
    	
    	if(animal.equals("Dog")) {
    		circus.addAnimal(new Dog(name, age, species, color));
    	}
    	else if(animal.equals("Bird")) {
    		circus.addAnimal(new Horse(name, age, species, color));
    	}
    	else if(animal.equals("Horse")) {
    		circus.addAnimal(new Horse(name, age, species, color));
    	}
    	else if(animal.equals("Lion")) {
    		circus.addAnimal(new Lion(name, age, species, color));
    	}
    }
	
    // handleAddPerson()
    // Student Code
    public static void handleAddPerson(Circus circus, Scanner scanner) {
    	String person, name, job;
    	int age, yearsWorked;
    	
    	System.out.print("Enter person type: ");
    	person = scanner.nextLine();
    	
    	System.out.print("\nEnter name: ");
    	name = scanner.nextLine();
    	
    	System.out.print("\nEnter age: ");
    	age = scanner.nextInt();
    	scanner.nextLine();
    	
    	System.out.print("\nEnter number of years worked: ");
    	yearsWorked = scanner.nextInt();
    	scanner.nextLine();
    	
    	System.out.println("\nEnter job: ");
    	job = scanner.nextLine();
    	
    	if(person.equals("Acrobatic")) {
    		circus.addPerson(new Acrobatic(name, age, yearsWorked, job));
    	}
    	else if(person.equals("Clerk")) {
    		circus.addPerson(new Acrobatic(name, age, yearsWorked, job));
    	}
    	
    	
    	
    }
	
    // handleAddBuilding()
    // Student Code
    public static void handleAddBuilding(Circus circus, Scanner scanner) {
    	String building, color;
    	double length, width;
    	
    	System.out.print("Enter building type: ");
    	building = scanner.nextLine();
    	
    	System.out.print("\nEnter building color: ");
    	color = scanner.nextLine();
    	
    	System.out.print("\nEnter building length: ");
    	length = scanner.nextDouble();
    	scanner.nextLine();
    	
    	System.out.print("Enter building width: ");
    	width = scanner.nextDouble();
    	scanner.nextLine();
    	
    	if(building.equals("Arena")) {
    		circus.addBuilding(new Arena(color, length, width));
    	}
    	else if(building.equals("Ticketing Office")) {
    		circus.addBuilding(new TicketingOffice(color, length, width));
    	}
    }
    	

    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = scanner.nextInt();
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("\nEnter your choice: ");
            int customerType = scanner.nextInt();
            scanner.nextLine();

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("\nEnter your choice: ");
            int seatLocation = scanner.nextInt();
            scanner.nextLine();

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            System.out.print("Enter number of tickets: ");
            int numberOfTickets = scanner.nextInt();
            scanner.nextLine();

            // Calculate discounts and total price for this batch of tickets
            // Student Code
            double total = (basePrice * seatMultiplier * (1 - seatDiscount) * (1 - customerDiscount) * (1 - dayDiscount)) * numberOfTickets;       

            // Add to total amount
            // Student Code
            totalAmount += total;        

            // Append details of this batch to the ticket details
            // Student Code
            ticketDetails.append(String.format("\nTickets: " + numberOfTickets + "\nCustomer type: " + customerTypeName + "\nDay: " + selectedDay));
            

            // Append details of this batch to the ticket details
            // Student Code 
            ticketDetails.append(String.format("\nSeat discount: %.0f\nCustomer discount: %.0f\nDay discount: %.0f", seatDiscount * 100, customerDiscount * 100, dayDiscount * 100));

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
    }


   
}
