
// Program to use HashSet to remove duplicates from a list 
import java.util.ArrayList;
import java.util.HashSet;

public class RemoveDuplicate
{
    public static void main(String[] args) 
    {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(10);
        list.add(15);
        list.add(10);
        list.add(5);
        HashSet<Integer> hs = new HashSet<>(list);
        System.out.println(hs);
    }
}