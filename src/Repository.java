import java.time.LocalDate;
import java.util.ArrayList;

public class Repository {

    private static int id = 0;


    ArrayList<Entry> entries = new ArrayList<>();


    public void addEntry(double saleValue, TypeEntry type, int orderNumber) {
        Entry entry = new Entry(saleValue, type, orderNumber);
        entries.add(entry);

    }

    public ArrayList<Entry> getEntries() {
        return entries;
    }

    public ArrayList<Entry> findByDateRange(LocalDate startDate, LocalDate endDate) {
        ArrayList<Entry> result = new ArrayList<>();

        for (Entry entry : entries) {
            if (!entry.getDate().isBefore(startDate) && !entry.getDate().isAfter(endDate)) {
                result.add(entry);
            }
        }

        return result;
    }

    public boolean orderExists(int orderNumber) {
        for (Entry entry : entries) {
            if (entry.getOrderNumber() == orderNumber) {
                return true;
            }
        }
        return false;
    }

    public boolean deleteByOrderNumber(int orderNumber) {
        for (Entry entry : entries) {
            if (entry.getOrderNumber() == orderNumber) {
                entries.remove(entry);
                return true; // removido com sucesso
            }
        }
        return false;
    }

    public Entry findByOrderNumber(int orderNumber) {
        for (Entry entry : entries) {
            if (entry.getOrderNumber() == orderNumber) {
                return entry;
            }
        }
        return null;
    }

    public static int getId() {
        return id;
    }

    public static void setId(int id) {
        Repository.id = id;
    }
}
