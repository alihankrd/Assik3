public class Main {
    public static void main(String[] args) {

        BST<Integer, String> tree = new BST<>();

        tree.put(5, "Five");
        tree.put(3, "Three");
        tree.put(7, "Seven");

        System.out.println(tree.get(5));
        System.out.println(tree.get(3));
        System.out.println(tree.size());

        System.out.println("---- ITERATION ----");

        for (var elem : tree) {
            System.out.println("key = " + elem.getKey() + ", value = " + elem.getValue());
        }
    }
}


