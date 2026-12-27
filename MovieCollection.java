class Movie {
    String title;
    String genre;
    int year;
    double rating;

    // Constructor
    Movie(String title, String genre, int year, double rating) {
        this.title = title;
        this.genre = genre;
        this.year = year;
        this.rating = rating;
    }

    // Display movie details
    void displayMovie() {
        System.out.println("Movie: " + title);
        System.out.println("Genre: " + genre);
        System.out.println("Year: " + year);
        System.out.println("Rating: " + rating + "/10");
        System.out.println("----------------------");
    }
}

public class MovieCollection {
    public static void main(String[] args) {

        Movie m1 = new Movie("Inception", "Sci-Fi", 2010, 8.8);
        Movie m2 = new Movie("Interstellar", "Sci-Fi", 2014, 8.7);
        Movie m3 = new Movie("3 Idiots", "Comedy/Drama", 2009, 8.4);

        System.out.println("MY MOVIE COLLECTION");
        System.out.println("======================");

        m1.displayMovie();
        m2.displayMovie();
        m3.displayMovie();
    }
}
