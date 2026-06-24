import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add("Java");
        list.add("DSA");
        list.add("Project");

        System.out.println("Linked List: " + list);

        list.remove("DSA");

        System.out.println("After Removal: " + list);
    }
}
