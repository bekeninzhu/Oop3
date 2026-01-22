public class Veterinarian extends Person {
    private String specialty;
    private int experience;

    // Конструктор
    public Veterinarian(int id, String name, String specialty, int experience) {
        super(id, name);  // Parent кластың конструкторын шақыру
        this.specialty = specialty;
        this.experience = experience;
    }

    // Мамандық және тәжірибе алу/орнату әдістері
    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    // Жұмыс жасау әдісін қайта анықтау
    @Override
    public void work() {
        System.out.println("Dr. " + getName() + " is performing surgery.");
    }

    @Override
    public String toString() {
        return "Vet{" + super.toString() + ", specialty='" + specialty + "', exp=" + experience + "}";
    }
}
