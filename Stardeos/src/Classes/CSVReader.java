package Classes;

import java.io.*;
import java.util.*;

public class CSVReader {
    public static List<Movie> LoadMovies(String pathFile){
        List<Movie> movies=new ArrayList<>();

        try (BufferedReader buffer_reader=new BufferedReader(new FileReader("movieList.txt"))){
            String line;
            while ((line=buffer_reader.readLine())!=null) {

                String [] values=line.split(",");
                
                String id=values[0];
                String title=values[1];
                String genre=values[2];
                short duration=Short.parseShort(values[3]);

                movies.add(new Movie(id, title, genre, duration));
            }
        }
         catch (Exception e) {
            System.out.println("Error loading the file.");
        }
        return movies;
    }
    
    public static List<Plan> LoadPlans(String pathFile){
        List<Plan> plans=new ArrayList<>();

        try (BufferedReader buffer_reader=new BufferedReader(new FileReader("planList.txt"))){
            String line;
            while ((line=buffer_reader.readLine())!=null) {

                String [] values=line.split(",");
                
                short id=Short.parseShort(values[0]);
                String name=values[1];
                short screens=Short.parseShort(values[2]);
                String quality=values[3];

                plans.add(new Plan(id, name, screens, quality));
            }
        }
         catch (Exception e) {
            System.out.println("Error loading the file.");
        }
        return plans;
    }
}



