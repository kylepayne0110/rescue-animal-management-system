import java.util.ArrayList;
import java.util.Scanner;


public class Driver {
    private static ArrayList<Dog> dogList = new ArrayList<Dog>();   // Declares and initializes an ArrayList called dogList that holds the dog objects
    private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();   // Declares and initializes an ArrayList called monkeyList that holds the monkey objects

    // Instance variables (if needed)

    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);   // initialize a Scanner object to get input from keyboard
        String userInput;   // initialize user input field for while loop that displays the menu

        initializeDogList();
        initializeMonkeyList();

        // Add a loop that displays the menu, accepts the users input and then verifies it
        // and takes the appropriate action.
	    // For the project submission you must also include input validation with try and catch
        // and appropriate feedback to the user.
        // Hint: create a Scanner and pass it to the necessary
        // methods 
	    // Hint: Menu options 4, 5, and 6 should all connect to the printAnimals() method.

        // keep displaying the menu until user input == "q"
        while (true) {

            displayMenu();   // display the menu
            userInput = scnr.nextLine().trim();   // get userinput and put into userInput field and trim spaces

            if (userInput.equalsIgnoreCase("q")) {
                System.out.println("Exiting menu");
                break;
            }

            switch (userInput) {
                case "1":
                    intakeNewDog(scnr);
                    break;
                case "2":
                    intakeNewMonkey(scnr);
                    break;
                case "3":
                    reserveAnimal(scnr);
                    break;
                case "4":
                    printAnimals("dog");
                    break;
                case "5":
                    printAnimals("monkey");
                    break;
                case "6":
                    printAnimals("available");
                    break;
                default:
                    System.out.println("Invalid menu selection. Please try again.");
            }
        }
    }

    // This method prints the menu options
    public static void displayMenu() {
        System.out.println("\n\n");
        System.out.println("\t\t\t\tRescue Animal System Menu");
        System.out.println("[1] Intake a new dog");
        System.out.println("[2] Intake a new monkey");
        System.out.println("[3] Reserve an animal");
        System.out.println("[4] Print a list of all dogs");
        System.out.println("[5] Print a list of all monkeys");
        System.out.println("[6] Print a list of all animals that are not reserved");
        System.out.println("[q] Quit application");
        System.out.println();
        System.out.println("Enter a menu selection");
    }


    // Adds dogs to a list for testing
    public static void initializeDogList() {
        Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6", "05-12-2019", "United States", "intake", false, "United States");   // initialize a Dog object
        Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", false, "United States");   // initialize a Dog object
        Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6", "12-12-2019", "Canada", "in service", true, "Canada");   // initialize a Dog object

        dogList.add(dog1);   // add the Dog object to the dogList ArrayList
        dogList.add(dog2);   // add the Dog object to the dogList ArrayList
        dogList.add(dog3);   // add the Dog object to the dogList ArrayList
    }


    // Adds monkeys to a list for testing
    //Optional for testing
    public static void initializeMonkeyList() {
        Monkey monkey1 = new Monkey("George", "male", "2", "15.3", "03-10-2020", "United States",
                "intake", false, "United States", 20, 24, 22, "Capuchin");   // initialize a monkey object

        Monkey monkey2 = new Monkey("Luna", "female", "4", "18.0", "07-21-2019", "Brazil",
                "Phase I", false, "Brazil", 22, 26, 24, "Marmoset");   // // initialize a monkey object

        Monkey monkey3 = new Monkey("Max", "male", "5", "20.5", "11-05-2018", "Canada",
                "in service", true, "Canada", 24, 28, 26, "Macaque");   //// initialize a monkey object

        monkeyList.add(monkey1);   // add the Monkey object to the monkeyList ArrayList
        monkeyList.add(monkey2);   // add the Monkey object to the monkeyList ArrayList
        monkeyList.add(monkey3);   // add the Monkey object to the monkeyList ArrayList  
    }


    // Complete the intakeNewDog method
    // The input validation to check that the dog is not already in the list
    // is done for you
    public static void intakeNewDog(Scanner scanner) {

        String name;
        String breed;
        String gender;
        String age;
        String weight;
        String acquisitionDate;
        String acquisitionCountry;
        String trainingStatus;
        boolean reserved;
        String serviceCountry;

        System.out.println("What is the dog's name?");
       name = scanner.nextLine();
        for(Dog dog: dogList) {
            if(dog.getName().equalsIgnoreCase(name)) {
                System.out.println("\n\nThis dog is already in our system\n\n");
                return; //returns to menu
            }
        }

        // get breed from user
        System.out.println("What is the breed of the dog?");
        breed = scanner.nextLine();

        // get gender from user
        System.out.println("What is the gender of the dog?");
        gender = scanner.nextLine();

        // get the age from the user
        System.out.println("What is the age of the dog?");
        age = scanner.nextLine();

        // get the weight from the user
        System.out.println("What is the weight of the dog");
        weight = scanner.nextLine();

        // get the acquisition date from the user
        System.out.println("What is the acuisition date?");
        acquisitionDate = scanner.nextLine();

        // get the acquisition country from the user
        System.out.println("What is the acquisition Country");
        acquisitionCountry = scanner.nextLine();

        // get the training status from the user
        System.out.println("What is the training status of the dog?");
        trainingStatus = scanner.nextLine();

        // get the reserfed status from the user
        System.out.println("Is the dog reserved?");
        reserved = Boolean.parseBoolean(scanner.nextLine());
        
        // get the service country from the user
        System.out.println("What is the Country of service?");
        serviceCountry = scanner.nextLine(); 

        // Add the code to instantiate a new dog and add it to the appropriate list

        Dog newDog = new Dog(name, breed, gender, age, weight, acquisitionDate, 
            acquisitionCountry, trainingStatus, reserved, serviceCountry);

        dogList.add(newDog);
        System.out.println("Dog successfully added to the system.");
    }

        // Complete intakeNewMonkey
	//Instantiate and add the new monkey to the appropriate list
        // For the project submission you must also  validate the input
	// to make sure the monkey doesn't already exist and the species type is allowed
        public static void intakeNewMonkey(Scanner scanner) {

            String name;
            String gender;
            String age;
            String weight;
            String acquisitionDate;
            String acquisitionCountry;
            String trainingStatus;
            boolean reserved;
            String serviceCountry;
            int tailLength;
            int height;
            int bodyLength;
            String species = "";   // will be set after validation
            boolean validSpecies = false;
            String[] speciesArray = {"Capuchin", "Guenon", "Macaque", "Marmoset", "Squirrel monkey", "Tamarin"};

            // get the monkeys name from input and check if it already exists in the monkeyList
            System.out.println("What is the monkeys name?");
            name = scanner.nextLine();
            for (Monkey monkey : monkeyList) {
                if (monkey.getName().equalsIgnoreCase(name)) {
                    System.out.println("\n\nThis monkey is already in our system\n\n");
                    return; //returns to menu
                }
            }

            // get gender from user
            System.out.println("What is the gender?");
            gender = scanner.nextLine();

            // get the age from the user
            System.out.println("What is the age?");
            age = scanner.nextLine();

            // get the weight from the user
            System.out.println("What is the weight?");
            weight = scanner.nextLine();

            // get acquisitionDate from user
            System.out.println("What is the date of acquisition?");
            acquisitionDate = scanner.nextLine();

            // get the acquisition Country
            System.out.println("What is the country of acquisition?");
            acquisitionCountry = scanner.nextLine();

            // get the training status
            System.out.println("What is the status of training?");
            trainingStatus = scanner.nextLine();

            // get the reserved status from the user
            System.out.println("Is the monkey reserved? (true/false)");
            reserved = Boolean.parseBoolean(scanner.nextLine());

            // get the service country from the user
            System.out.println("What is the Country of service?");
            serviceCountry = scanner.nextLine();

            // get the length of the tail of the monkey
            System.out.println("What is the tail length?");
            tailLength = Integer.parseInt(scanner.nextLine());

            // get the height of the monkey
            System.out.println("What is the height?");
            height = Integer.parseInt(scanner.nextLine());

            // get the body length of the monkey
            System.out.println("What is the body length?");
            bodyLength = Integer.parseInt(scanner.nextLine());

            // get the species of the monkey and validate against the allowed list
            while (!validSpecies) {
                System.out.println("What is the monkey's species? (Capuchin, Guenon, Macaque, Marmoset, Squirrel monkey, Tamarin)");
                species = scanner.nextLine().trim();

                // check if species is in the array
                for (String allowed : speciesArray) {
                    if (allowed.equalsIgnoreCase(species)) {
                        validSpecies = true;
                        break;
                    }
                }
                if (!validSpecies) {
                    System.out.println("Invalid species. Please enter one of the listed species.");
                }
            }

            // create the monkey and add it to the list
            Monkey newMonkey = new Monkey(
                    name, gender, age, weight, acquisitionDate, acquisitionCountry,
                    trainingStatus, reserved, serviceCountry,
                    tailLength, height, bodyLength, species
            );

            monkeyList.add(newMonkey);
            System.out.println("Monkey successfully added to the system.");


        }

        // Complete reserveAnimal
        // You will need to find the animal by animal type and in service country
        public static void reserveAnimal(Scanner scanner) {

            String animalType = "";
            String serviceCountry;
            boolean validType = false;       
            boolean found = false;                 

            // Get and validate animal type
            while (!validType) {
                System.out.println("What is the animal type? (dog or monkey)");
                animalType = scanner.nextLine().trim();

                if (animalType.equalsIgnoreCase("dog") || animalType.equalsIgnoreCase("monkey")) {
                    validType = true;
                } else {
                    System.out.println("That is not a valid type of animal. Please try again.");
                }
            }

            // Get in-service country
            System.out.println("What is the in-service country?");
            serviceCountry = scanner.nextLine().trim();

            // Check dogs
            if (animalType.equalsIgnoreCase("dog")) {
                for (Dog dog : dogList) {
                    if (!dog.getReserved() && dog.getInServiceCountry().equalsIgnoreCase(serviceCountry)) {
                        dog.setReserved(true);
                        System.out.println("You have reserved " + dog.getName());
                        found = true;
                        break;
                    }
                }
            }
            // Check monkeys
            else if (animalType.equalsIgnoreCase("monkey")) {
                for (Monkey monkey : monkeyList) {
                    if (!monkey.getReserved() && monkey.getInServiceCountry().equalsIgnoreCase(serviceCountry)) {
                        monkey.setReserved(true);
                        System.out.println("You have reserved " + monkey.getName());
                        found = true;
                        break;
                    }
                }
            }

            if (!found) {
                System.out.println("There are no " + animalType.toLowerCase()
                        + "s available in " + serviceCountry + ".");
            }
        }

        // Complete printAnimals
        // Include the animal name, status, acquisition country and if the animal is reserved.
	// Remember that this method connects to three different menu items.
        // The printAnimals() method has three different outputs
        // based on the listType parameter
        // dog - prints the list of dogs
        // monkey - prints the list of monkeys
        // available - prints a combined list of all animals that are
        // fully trained ("in service") but not reserved 
	// Remember that you only have to fully implement ONE of these lists. 
	// The other lists can have a print statement saying "This option needs to be implemented".
	// To score "exemplary" you must correctly implement the "available" list.
        public static void printAnimals(String listType) {

            boolean foundAny = false;            

            // listType as dog
            // list all dogs names and certain info
            if (listType.equalsIgnoreCase("dog")) {
                for (Dog dog : dogList) {
                    System.out.println("Name: " + dog.getName());
                    System.out.println("Training status: " + dog.getTrainingStatus());
                    System.out.println("Acquisition country: " + dog.getAcquisitionLocation());
                    System.out.println("Reserved: " + dog.getReserved());
                    System.out.println("Breed: " + dog.getBreed());
                }
            }
            // listType as monkey
            // list all monkeys names and certain info
            else if (listType.equalsIgnoreCase("monkey")) {
                for (Monkey monkey : monkeyList) {
                    System.out.println("Name: " + monkey.getName());
                    System.out.println("Training status: " + monkey.getTrainingStatus());
                    System.out.println("Acquisition country: " + monkey.getAcquisitionLocation());
                    System.out.println("Reserved: " + monkey.getReserved());
                    System.out.println("Species: " + monkey.getSpecies());
                }
            }
            // listType as available
            // list all animals in service and not reserved
            else if (listType.equalsIgnoreCase("available")) {

                // dogs
                for (Dog dog : dogList) {
                    if (dog.getTrainingStatus().equalsIgnoreCase("in service")
                            && !dog.getReserved()) {
                        System.out.println("Animal type: Dog");
                        System.out.println("Name: " + dog.getName());
                        System.out.println("Training status: " + dog.getTrainingStatus());
                        System.out.println("Acquisition country: " + dog.getAcquisitionLocation());
                        System.out.println("Reserved: " + dog.getReserved());
                        foundAny = true;
                    }
                }
                // monkeys
                for (Monkey monkey : monkeyList) {
                    if (monkey.getTrainingStatus().equalsIgnoreCase("in service")
                            && !monkey.getReserved()) {
                        System.out.println("Animal type: Monkey");
                        System.out.println("Name: " + monkey.getName());
                        System.out.println("Training status: " + monkey.getTrainingStatus());
                        System.out.println("Acquisition country: " + monkey.getAcquisitionLocation());
                        System.out.println("Reserved: " + monkey.getReserved());
                        foundAny = true;
                    }
                }

                if (!foundAny) {
                    System.out.println("There are no animals in service that are available.");
                }
            }
        }
}

