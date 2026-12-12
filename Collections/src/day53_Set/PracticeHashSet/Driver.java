package Set.day53.PracticeHashSet;

public class Driver {

    static void main(String[] args) {
        for (String s : new String[]{"banglore", "delhi"})
        {
            int h = s.hashCode();
            int index = (h ^ (h >>> 16)) & 15;
            System.out.println(s + " -> " + index);
        }
    }
}
