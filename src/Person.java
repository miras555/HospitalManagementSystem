public class Person {
    protected int id;
    private String name = "Unknown";
    private int age;
    private static int idGenerator = 1;
    public Person() { id = idGenerator++; }
    public Person(String name, int age) { this(); setName(name); setAge(age); }
    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public void setName(String name) { if (name != null && !name.isBlank()) this.name = name.trim(); }
    public void setAge(int age) { if (age >= 0 && age <= 120) this.age = age; }
    String summary() { return "name=" + getName() + ", age=" + getAge(); }
    public void displayInfo() { System.out.println(toString()); }
    @Override public String toString() { return "Person{id=" + id + ", " + summary() + "}"; }
}
