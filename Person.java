public abstract class Person {
    private int id;
    private String name;

    // Конструктор
    public Person(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // ID алу әдісі
    public int getId() {
        return id;
    }

    // Аты алу әдісі
    public String getName() {
        return name;
    }

    // Балалар кластарда жүзеге асырылуы тиіс абстрактілі әдіс
    public abstract void work();

    // Класс туралы ақпаратты шығару әдісі
    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "'}";
    }
}

