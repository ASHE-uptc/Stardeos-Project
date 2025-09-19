package Classes;
import java.time.LocalDateTime;


public class Subscription {
    private User sus_user=new User(null, null, null);
    private Plan sus_plan=new Plan(0, null, 0, null);
    private LocalDateTime sus_startDate;
    private LocalDateTime sus_endDate;
    
    public Subscription(User sus_user, Plan sus_plan, LocalDateTime sus_startDate, LocalDateTime sus_endDate) {
        this.sus_user = sus_user;
        this.sus_plan = sus_plan;
        this.sus_startDate = sus_startDate;
        this.sus_endDate = sus_endDate;
    }

    public User getSus_user() {
        return sus_user;
    }

    public void setSus_user(User sus_user) {
        this.sus_user = sus_user;
    }

    public Plan getSus_plan() {
        return sus_plan;
    }

    public void setSus_plan(Plan sus_plan) {
        this.sus_plan = sus_plan;
    }

    public LocalDateTime getSus_startDate() {
        return sus_startDate;
    }

    public void setSus_startDate(LocalDateTime sus_startDate) {
        this.sus_startDate = sus_startDate;
    }

    public LocalDateTime getSus_endDate() {
        return sus_endDate;
    }

    public void setSus_endDate(LocalDateTime sus_endDate) {
        this.sus_endDate = sus_endDate;
    }

    @Override
    public String toString() {
        return "Subscription Information: \nUser= " + sus_user + "\nPlan= " + sus_plan + "\nStart Date= " + sus_startDate
                + "\nEnd Date= " + sus_endDate +"\n";
    }

    

}

