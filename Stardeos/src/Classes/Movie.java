package Classes;

public class Movie {
    private String mov_id;
    private String mov_title;
    private String mov_genre;
    private short mov_duration;

    public Movie(String mov_id, String mov_title, String mov_genre, short mov_duration) {
        this.mov_id = mov_id;
        this.mov_title = mov_title;
        this.mov_genre = mov_genre;
        this.mov_duration = mov_duration;
    }

    public Movie(Object mov_id2, Object mov_title2, Object mov_genre2, int mov_duration2) {
        //TODO Auto-generated constructor stub
    }

    public String getMov_id() {
        return mov_id;
    }

    public void setMov_id(String mov_id) {
        this.mov_id = mov_id;
    }

    public String getMov_title() {
        return mov_title;
    }

    public void setMov_title(String mov_title) {
        this.mov_title = mov_title;
    }

    public String getMov_genre() {
        return mov_genre;
    }

    public void setMov_genre(String mov_genre) {
        this.mov_genre = mov_genre;
    }

    public short getMov_duration() {
        return mov_duration;
    }

    public void setMov_duration(short mov_duration) {
        this.mov_duration = mov_duration;
    }

    @Override
    public String toString() {
        return "\nMovie Information: \nMovie id= " + mov_id + "\nTitle= " + mov_title + "\nGenre= " + mov_genre + "\nDuration= "+ mov_duration+"min"+"\n";
    }

    
}
