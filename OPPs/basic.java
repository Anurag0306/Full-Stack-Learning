package OPPs;

// Class representing a person
class Person {
    public String name;
    private int age;
    protected String city;
    String country;

    public Person(String name, int age, String city, String country) {
        this.name = name;
        this.age = age;
        this.city = city;
        this.country = country;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}

public class basic {
    public static void main(String[] args) {
        // Create object
        Person p1 = new Person("Anurag", 25, "Delhi", "India");

        // Access fields
        System.out.println("Name: " + p1.name);
        System.out.println("Age: " + p1.getAge());
        System.out.println("City: " + p1.city);
        System.out.println("Country: " + p1.country);

        // Update private field
        p1.setAge(26);
        System.out.println("Updated Age: " + p1.getAge());
    }
}
