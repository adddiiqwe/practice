import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<String> books1 = new ArrayList<>();
        books1.add("Harry Potter");
        books1.add("Hobbit");
        books1.add("Narnia");

        ArrayList<String> books2 = new ArrayList<>();
        books2.add("Hobbit");
        books2.add("Dune");
        books2.add("Narnia");

        ArrayList<String> result = new ArrayList<>();

        result.addAll(books1);

        for (int i = 0; i < books2.size(); i++) {
            String book = books2.get(i);

            if (!result.contains(book)) {
                result.add(book);
                    }
                }
        System.out.println(result);
    }
}