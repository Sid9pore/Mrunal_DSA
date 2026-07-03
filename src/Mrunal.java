import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

class Employee{
    String name;
    String dept;
    int salary;
    public Employee(String name, String dept, int salary){
        this.name= name;
        this.dept= dept;
        this.salary=salary;
    }

}
public class Mrunal{
    public static void main(String[] args) {
        List<Integer> sid = Arrays.asList(335, 876, 911, 267, 550,100);
        System.out.println(sid.stream().skip((sid.size()-1)).findFirst().get());
    }

}