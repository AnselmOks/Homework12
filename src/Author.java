public class Author {

    private String name;
    private String lastName;

    public String getLastName() {
        return lastName;
    }

    public String getName() {
        return name;
    }

    public Author(String name, String lastName) {
        this.name = name;
        this.lastName = lastName;
    }
}
