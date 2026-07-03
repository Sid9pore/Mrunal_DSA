import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Features {
    public static void main(String[] args) {
        List<Integer> li = new ArrayList<Integer>();
        li.add(15);
        li.add(25);
        li.add(5);

        List<Integer> li1 = new ArrayList<Integer>();

        li1= li.stream().filter(i->i>=15).collect(Collectors.toList());
        li1.stream().forEach(i-> System.out.println(i));
    }
}
