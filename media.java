import java.util.ArrayList;

public class media {
    // Fields
    private String name;
    private int duration; // in minutes
    private String director;
    private ArrayList<String> cast;


    // Constructor
    public media(String name, int duration) {
        this.name = name;
        this.duration = duration;
        this.cast = new ArrayList<>();
    }

    // Getters
    public String getName() { return name; }
    public int getDuration() { return duration; }
    public String getDirector() { return director; }
    public ArrayList<String> getCast() { return cast; }

    // Setters
    public void setDirector(String director) { this.director = director; }


    // Overloaded: add multiple actors at once
    public void addCastMember(String... actors) {
        for (String actor : actors) {
            cast.add(actor);
        }
    }

    // Print info
    public void printInfo() {
        System.out.println("------------------------------------------------------------------------");
        System.out.println("Title: " + name);
        System.out.println("Duration: " + duration + " minutes");
        System.out.println("Director: " + director);
        System.out.println("Top cast: " + String.join(", ", cast));
        System.out.println("------------------------------------------------------------------------");
    }
}
