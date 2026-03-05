import java.util.ArrayList;

public class HistoryService {

    private ArrayList<String> history = new ArrayList<>();

    public void add(String record) {
        history.add(record);
    }

    public void show() {
        if (history.isEmpty()) {
            System.out.println("No history available.");
            return;
        }

        System.out.println("---- History ----");
        for (String item : history) {
            System.out.println(item);
        }
    }

    public void clear() {
        history.clear();
        System.out.println("History cleared.");
    }
}
