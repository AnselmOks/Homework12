public class Main {
    public static void main(String[] args) {

        Author author1 = new Author("Лев", "Толстой");
        Author author2 = new Author("Эрнест", "Хемингуэй");

        Book book1 = new Book("Война и мир", 1867, author1);
        Book book2 = new Book("Фиеста", 1925, author2);

        System.out.println(book2.getAuthor().getLastName());
        System.out.println(book2.getYear());

        book2.setYear(1926);

        System.out.println(book2.getYear());

    }
}