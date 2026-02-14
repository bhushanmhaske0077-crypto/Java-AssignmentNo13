
// Program to find frequency of elements in ArrayList 
import java.util.ArrayList;
import java.util.HashMap;

public class FrequancyArrayList 
{
    public static void main(String[] args) 
    {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(40);
        list.add(30);
        list.add(30);
        list.add(10);
        list.add(40);
        HashMap<Integer, Integer> map = new HashMap<>();
        for (Integer no : list) 
        {
            map.put(no, map.getOrDefault(no, 0) + 1);
        }
        System.out.println(map);
    }
}