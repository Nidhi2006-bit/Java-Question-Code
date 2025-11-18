public class Movie {
    String name, genre;
    double rating;
    static String industry = "Bollywood";

    Movie(String n, String g, double r) {
        name = n;
        genre = g;
        rating = r;
    }

    void display() {
        System.out.println("Movie: " + name + ", Genre: " + genre + ", Rating: " + rating + ", Industry: " + industry);
    }

    public static void main(String[] args) {
        Movie m1 = new Movie("3 Idiots", "Comedy/Drama", 9.0);
        m1.display();
    }
}
