package Classes;
import java.util.ArrayList;
import java.util.List;

public class User {
    private String user_name;
    private String user_id;
    private List<History> user_history;

    public User(String user_name, String user_id, List user_history) {
        this.user_name = user_name;
        this.user_id = user_id;
        this.user_history = new ArrayList<>();
    }

    public String getUser_name() {
        return user_name;
    }



    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }



    public String getUser_id() {
        return user_id;
    }



    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }



    public List getUser_history() {
        return user_history;
    }



    public void setUser_history(List user_history) {
        this.user_history = user_history;
    }



    @Override
    public String toString() {
        return "User Information: "+"\nName:" + user_name + "\nId=" + user_id;
    }

    public List<History> getHistory() {
        return user_history;
    }

    public void addHistory(History h) {
        user_history.add(h);
    }
}
