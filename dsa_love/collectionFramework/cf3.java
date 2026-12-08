package dsa_love.collectionFramework;

import java.util.HashMap;
import java.util.Map;

public class cf3 {
    // lec 25
    // map interface - parent
    // children who can implement
    // hashmap , treemap , enum map ,linked hash map , weak hash map
    // key value pair for every entry
    // key are unique
    // hashmap order is not maintained
    // order can be mainitained in linkedhasp map
    // sorted in treemap
    // hashmap allows one null key and multiple null values
    // hashtable does not allow null values and keys

    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();

        map.put("in", "India");
        // map.put("in", "India2"); //overrides - the value will be updated with latest
        // one
        map.put("aus", "australia");
        map.put("us", "united states");
        map.put("np", "nepal");

        System.out.println(map);

        Map<String, String> map2 = new HashMap<>();
        map2.put("br", "brazil");

        System.out.println("before : " + map2);
        map2.putAll(map);
        System.out.println("after : " + map2);

        map2.remove("np");
        System.out.println("after removal : " + map2);

        System.out.println(map2.size());
        // map2.clear();
        // System.out.println("after clear : " + map2);

        System.out.println(map2.containsKey("us"));

        System.out.println(map2.containsValue("India"));

        map2.putIfAbsent("in", "India3");
        System.out.println("after putIfAbsent : " + map2);

        System.out.println(map2.get("br"));

        System.out.println(map2.getOrDefault("en", null));

        map2.replace("in", "indonesia");
        System.out.println("after replace : " + map2);

        System.out.println(map2.keySet());

        System.out.println(map2.values());

        System.out.println(map2.entrySet());

        for (Map.Entry<String, String> entry : map2.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

    }

}
