import java.util.*;
public class hashmapAlpha {
    public static void main(String[] args) {
        HashMap <String, Integer> map = new HashMap<>();

        //add
        map.put("India", 140);
        map.put("US", 40);
        map.put("China", 160);

        //print all
        System.out.println(map);

        //remove
        // map.remove("India");
        // System.out.println(map);


        //searching
        // if(map.containsKey("US")){
        //     System.out.println("Key is present");
        // }else{
        //     System.out.println("Key is absent");
        // }



        //Iterator
        for(Map.Entry<String, Integer> e: map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        System.out.println(map.size()); //HashMap Size
    }
}
