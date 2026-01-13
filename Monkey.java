public class Monkey extends RescueAnimal {
    
    private int tailLength;
    private int height;
    private int bodyLength;
    private String species;

    // Constructor with no arguments
    public Monkey() {
    }

    // Constructor that takes in arguments and intializes both inherited fields and monkey specific fields
    public Monkey(String name, String gender, String age, String weight, String acquisitionDate, String acquisitionCountry, 
        String trainingStatus, boolean reserved, String inServiceCountry, int tailLength, int height, int bodyLength, String species) {
        this.tailLength = tailLength;
        this.height = height;
        this.bodyLength = bodyLength;
        this.species = species;
        setName(name);
        setGender(gender);
        setAge(age);
        setWeight(weight);
        setAcquisitionDate(acquisitionDate);
        setAcquisitionLocation(acquisitionCountry);
        setTrainingStatus(trainingStatus);
        setReserved(reserved);
        setInServiceCountry(inServiceCountry);
		setAnimalType("monkey"); // This line ensures animalType is set.
    }

    // Setter for tailLength
    public void setTailLength(int tailLength) {
        this.tailLength = tailLength;
    }

    // Getter for tailLength
    public int getTailLength() {
        return tailLength;
    }

    // Setter for height
    public void setHeight(int height) {
        this.height = height;
    }

    // Getter for height
    public int getHeight() {
        return height;
    }

    // Setter for bodyLength
    public void setBodyLength(int bodyLength) {
        this.bodyLength = bodyLength;
    }

    // Getter for bodyLength
    public int getBodyLength() {
        return bodyLength;
    }

    // Setter for species
    public void setSpecies(String species) {
        this.species = species;
    }

    // Getter for species
    public String getSpecies() {
        return species;
    }
}
