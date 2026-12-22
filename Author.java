
public class Author {

    int authorId;
    String authorName;
    String country;

    Author(int id, String name, String country) {

        authorId = id;
        authorName = name;
        this.country = country;
    }

    void display() {

        System.out.println("Author ID: " + authorId);
        System.out.println("Author Name: " + authorName);
        System.out.println("Country: " + country);
        System.out.println("--------------------");
    }
}
