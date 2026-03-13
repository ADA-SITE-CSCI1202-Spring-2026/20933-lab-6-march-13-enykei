public class Animal
{
    String animalName;
    String ownerName;
    int age;

    public Animal(String animalName, String ownerName, int age)
    {
        this.animalName = animalName;
        this.ownerName = ownerName;
        this.age = age;
    }

    public String getAnimalName() { return animalName; }
    public void setAnimalName(String animalName) { this.animalName = animalName; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public int getAge() { return age; }

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return String.format("Animal[Name: %s, Owner: %s, Age: %d]", 
                animalName, ownerName, age);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Animal animal = (Animal) obj;
        return age == animal.age && 
               animalName.equals(animal.animalName) && 
               ownerName.equals(animal.ownerName);
    }
}