package Classes;

public class Plan {
    private short plan_id;
    private String plan_name;
    private short plan_screens;
    private String plan_quality;

   

    public Plan(short plan_id, String plan_name, short plan_screens, String plan_quality) {
        this.plan_id = plan_id;
        this.plan_name = plan_name;
        this.plan_screens = plan_screens;
        this.plan_quality = plan_quality;
    }

    public Plan(int plan_id2, Object plan_name2, int plan_screens2, Object plan_quality2) {
        //TODO Auto-generated constructor stub
    }

    public short getPlan_id() {
        return plan_id;
    }

    public void setPlan_id(short plan_id) {
        this.plan_id = plan_id;
    }

    public String getPlan_name() {
        return plan_name;
    }

    public void setPlan_name(String plan_name) {
        this.plan_name = plan_name;
    }

    public short getPlan_screens() {
        return plan_screens;
    }

    public void setPlan_screens(short plan_screens) {
        this.plan_screens = plan_screens;
    }

    public String getPlan_quality() {
        return plan_quality;
    }

    public void setPlan_quality(String plan_quality) {
        this.plan_quality = plan_quality;
    }

    @Override
    public String toString() {
        return "\nPlan Information: \nPlan id= " + plan_id + "\nPlan Name= " + plan_name + "\nScreens= " + plan_screens
                + "\nQuality= " + plan_quality+"\n°°°°°°°°°°°°°°°°°°°°°°°°°°°°°°°°°°";
    }    
}

