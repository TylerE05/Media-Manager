import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Create movie objects
        movie m1 = new movie("Dog Day Afternoon (1975)", 125 , "Movie 1");
        m1.setDirector("Sidney Lumet");
        m1.addCastMember("Al Pacino", "John Cazale", "Charles Durning");

        movie m2 = new movie("In the Name of the Father (1993)", 133, "Movie 2");
        m2.setDirector("Jim Sheridan");
        m2.addCastMember("Daniel Day-Lewis", "Emma Thompson", "Pete Postlethwaite");

        movie m3 = new movie("Raging Bull (1980)", 129, "Movie 3");
        m3.setDirector("Martin Scorsese");
        m3.addCastMember("Robert De Niro", "Joe Pesci", "Cathy Moriarty");

        // Store movies in a list
        ArrayList<media> movies = new ArrayList<>();
        movies.add(m1);
        movies.add(m2);
        movies.add(m3);

        // for-each Loop
        for (media m : movies) {
            m.printInfo(); // Calls overridden method in movie
        }
    }
}