
//Program to compare two ArrayLists 
import java.util.ArrayList;

public class CompareArrayList 
{
    public static void main(String[] args) 
    {
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(15);
        list1.add(20);
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(10);
        list2.add(15);
        list2.add(20);
        if (list1.equals(list2)) 
        {
            System.out.println("Both ArrayLists are equal");
        } 
        else 
        {
            System.out.println("ArrayLists are not equal");
        }
    }
}