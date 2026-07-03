import java.util.ArrayList;
import java.util.Collections;


class Movie implements Comparable<Movie> {
    private String name;
    private double rating;
    private int yr;

    public Movie(String name,double rating, int yr){
        this.name=name;
        this.rating= rating;
        this.yr=yr;
    }

    public int compareTo(Movie m){
        return this.yr-m.yr;
    }
    public String getName(){
        return name;
    }
    public double getRating(){
        return rating;
    }
    public int getYr(){
        return yr;
    }

}


public class Sample{
    public static void main(String[] args){
        ArrayList<Movie> a=new ArrayList<>();
        a.add(new Movie("Star Wars",8.7,1977));
        a.add(new Movie("Empire Strikes Back",8.8, 1980));
        a.add(new Movie("Return of the Jedi",8.4,1983));
        Collections.sort(a);
        System.out.println("Movies after sorting by year:");
        for(Movie m: a){
            System.out.println(m.getName() + " " + m.getRating() + " " + m.getYr());
        }
    }
}






