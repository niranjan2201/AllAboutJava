import java.util.HashSet;
import java.util.Iterator;

public class Hashset{
    public static void main (String[] args){

        //Hashset does not stores duplicate values 
        //it one accept null value once
        //TimeComplexity for search , delete, add is O(1) Fast
        //No order Guarantee


        HashSet<Integer> set = new HashSet<>();
        //adding element
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);

        //printing all element
        System.out.println(set);
    
        //search (Contains)
        if( !set.contains(1)){
            System.out.println("set does not contain 1");
        }else if (set.contains(4)) {
            System.out.println("Set contain 4");
        }

        //deleting element
        set.remove(3);
        System.out.println("3 is removed from set");
        System.out.println(set);

        //Iterator
        //printing all the element one by one like resultset in jdbc
        Iterator it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        
        //isEmpty
        if (!set.isEmpty()) {
            System.out.println("Set is not empty..");
        }
    }
}