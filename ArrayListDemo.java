import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(2);
        al.add(3);
        al.add(4);
        al.add(5);
        System.out.println(al);
        al.addFirst(1);
        al.addLast(6);
        System.out.println(al);
        al.add(0, 0);
        al.add(1, 8);
        System.out.println(al);
        // remove:-
        al.remove((Integer) 5);
        System.out.println(al);
        al.remove(5);
        System.out.println(al);
        System.out.println(al.size());
        System.out.println(al.indexOf(2));
        for (int i : al) {
            System.out.print(i + " ");
        }
    }
}