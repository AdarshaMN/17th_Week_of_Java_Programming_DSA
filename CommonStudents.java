import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class CommonStudents {
    
    public static void main(String[] args) {
        
        ArrayList<String> batch1 = new ArrayList<>();
        batch1.add("Adarsh");
        batch1.add("Vikash");
        batch1.add("virat");
        batch1.add("sachin");
        batch1.add("virat");

        ArrayList<String> batch2 = new ArrayList<>();
        batch2.add("Adarsh");
        batch2.add("Virat");
        batch2.add("virat");
        batch2.add("Dhoni");
        batch2.add("Kholi");

        ArrayList<String> commonStudent = getCommonStudent(batch1, batch2);
        System.out.println(commonStudent);

        ArrayList<String> listHashSet = getCommonStudentFast(batch1, batch2);
        System.out.println(listHashSet);

        ArrayList<String> hashMap = getCommonStudentSoFast(batch1, batch2);
        System.out.println(hashMap);
    }

    public static ArrayList<String> getCommonStudent(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        
        for(String name: list1) {
            if(list2.contains(name))
            {
                commonStudents.add(name);
            }
        }
        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentFast(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        
        HashSet<String> list1NamesSet = new HashSet<>();

        for(String name: list1) {
            list1NamesSet.add(name.toLowerCase());
        }
        for(String nameList2: list2) {
            if(list1NamesSet.contains(nameList2.toLowerCase())) {
                commonStudents.add(nameList2);
            }
        }
        return commonStudents;
    }

    public static ArrayList<String> getCommonStudentSoFast(ArrayList<String> list1, ArrayList<String> list2)
    {
        ArrayList<String> commonStudents = new ArrayList<>();
        
        HashMap<String, Integer> list1NamesMap = new HashMap<>();

        for(String name: list1) {
            list1NamesMap.put(name.toLowerCase(), 3);
        }

        for(String list2Name: list2) {

            if(list1NamesMap.containsKey(list2Name.toLowerCase())) {
                commonStudents.add(list2Name);
            }
        }
        return commonStudents;
    }

}
