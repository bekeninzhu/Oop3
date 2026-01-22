// ClinicMember.java
public abstract class ClinicMember {
    protected int id;
    protected String name;

    public ClinicMember(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract void work();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id=" + id + ", name='" + name + "'}";
    }
}