
//Program to convert ArrayList to array 
import java.util.ArrayList;

public class ArrayListToArray 
{
    public static void main(String[] args) 
    {
        ArrayList<String> list = new ArrayList<>();
        list.add("HTML");
        list.add("CSS");
        list.add("SQL");
        String[] arr = list.toArray(new String[0]);
        for (String st : arr) 
        {
            System.out.println(st);
        }
    }
}