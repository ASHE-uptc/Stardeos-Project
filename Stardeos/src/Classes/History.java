package Classes;
import java.time.LocalDateTime;

public class History {
    private User user=new User(null, null, null);
    private Movie movie=new Movie(null, null, null, 0);
    private LocalDateTime date;

    public History(User user, Movie movie, LocalDateTime date) {
        this.user = user;
        this.movie = movie;
        this.date = date;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    @Override
    public String toString() {
        return "\nHistory -------------------------------\n" + user + "\n" + movie + "\nDate= " + date + "\n";
    }

    
    
}
