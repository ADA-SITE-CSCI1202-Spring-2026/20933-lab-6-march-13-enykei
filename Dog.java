public class Dog extends Animal {
    private String breed;

    public Dog(String animalName, String ownerName, int age, String breed) {
        super(animalName, ownerName, age); 
        this.breed = breed;
    }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    @Override
    public String toString() {
        return String.format("Dog[Name: %s, Owner: %s, Age: %d, Breed: %s]", 
                getAnimalName(), getOwnerName(), getAge(), breed);
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        Dog dog = (Dog) obj;
        return breed.equals(dog.breed);
    }
}