import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import Classes.User;
import Classes.CSVReader;
import Classes.Plan;
import Classes.Subscription;
import Classes.History;
import Classes.Movie;


public class Main{
    
    public static void main(String[] args) throws Exception {
        boolean exit=false;
        Scanner ent=new Scanner(System.in);

        List<Movie> stardeosmovieList=CSVReader.LoadMovies("movieList.txt");
        List<Subscription> subscriptions = new ArrayList<>();
        List<Plan> stardeosplans=CSVReader.LoadPlans("planList.txt");

 
            System.out.println("Welcome to Stardeos User Register---------------------------- \n"); 
            System.out.print("Enter your name: ");
            String userName = ent.nextLine();
            System.out.print("Enter your ID: ");
            String userId = ent.nextLine();
            User user = new User(userName, userId, null);

            System.out.println("\nHi, "+user.getUser_name()+". Please Select a plan to create a susbcription:");

            for (Plan p : stardeosplans) {
                System.out.println(p);
            }

            System.out.println("Now, enter the id of your plan:");
            int identer=ent.nextInt();

            Plan selectedPlan = null;
            for (Plan p : stardeosplans) {
                if (p.getPlan_id() == identer) {
                    selectedPlan = p;
                    break;
                }
            }

            if (selectedPlan == null) {
                System.out.println("Invalid plan selected.");
            }

            LocalDateTime startDate = LocalDateTime.now();
            LocalDateTime endDate = startDate.plusDays(30);
            Subscription subscription = new Subscription(user, selectedPlan, startDate, endDate);
            subscriptions.add(subscription);
            
            
            System.out.println("You have selected the "+selectedPlan.getPlan_name()+" Plan\n");
           
        while (exit!=true) {
            System.out.println("Welcome to Stardeos---------------------------- \n"+ 
            "Choose an option:\n"+
            "1) See availiable movies\n"+
            "2) Add movie.\n"+
            "3) See User History.\n"+
            "4) See Subscription.\n"+
            "----------------------------------------------------------------------");
            short optn=ent.nextShort();
           
    
        
            switch (optn) {
                    case 1:
                        System.out.println("Room Catalog B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B=B");
                        System.out.println("This is our room catalog:");    
                        for (Movie m : stardeosmovieList) {
                            System.out.println(m);
                        }

                        System.out.println("-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+\n"+
                        "Enter 0 to back");

                        short op=ent.nextShort();

                        if (op==0) {
                            break;
                        }

                        break;

                    case 2:

                    System.out.println("Enter the ID of the movie you watched: ");
                    int movieId = ent.nextInt();
                    Movie selectedMovie = null;
                    for (Movie m : stardeosmovieList) {
                        if (Integer.parseInt(m.getMov_id()) == movieId) {
                            selectedMovie = m;
                            break;
                        }
                    }
                    if (selectedMovie != null) {
                        History history = new History(user, selectedMovie, LocalDateTime.now());
                        user.addHistory(history);
                        System.out.println("Movie added to history: " + selectedMovie.getMov_title());
                    } else {
                        System.out.println("Invalid movie ID.");
                    }
                    break;
                        
                    case 3:
                    
                    System.out.println("User history:");
                    for (History h : user.getHistory()) {
                        System.out.println(h);
                    }
                    System.out.println("-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+\n"+
                        "Enter 0 to back");

                        short op2=ent.nextShort();

                        if (op2==0) {
                            break;
                        }

                    case 4:
                    System.out.println("\nYour Subscription: ------------------");
                    System.out.println(selectedPlan);
                    System.out.println("-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+\n"+
                        "Enter 0 to back");

                        short op3=ent.nextShort();

                        if (op3==0) {
                            break;
                        }
                    break;
            }
        }  
    }
}



