import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class Repository {

    private static final String FILE_PATH = "entries.json";
    private static int id = 0;

    public void saveToJson() {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < entries.size(); i++) {
            Entry e = entries.get(i);
            sb.append("  {\n");
            sb.append("    \"type\": \"").append(e.getType()).append("\",\n");
            sb.append("    \"orderNumber\": ").append(e.getOrderNumber()).append(",\n");
            sb.append("    \"saleValue\": ").append(e.getSaleValue()).append(",\n");
            sb.append("    \"date\": \"").append(e.getDate()).append("\"\n");
            sb.append("  }");
            if (i < entries.size() - 1) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");

        try (Writer writer = new FileWriter(FILE_PATH)) {
            writer.write(sb.toString());
            System.out.println("Dados salvos em " + FILE_PATH);
        } catch (IOException e) {
            System.out.println("Erro ao salvar: " + e.getMessage());
        }
    }

    public void loadFromJson() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("Nenhum arquivo encontrado. Iniciando vazio.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) sb.append(line).append("\n");

            String content = sb.toString().trim();

            content = content.substring(1, content.length() - 1).trim();

            if (content.isEmpty()) return;

            String[] objects = content.split("\\},\\s*\\{");

            for (String obj : objects) {
                obj = obj.replace("{", "").replace("}", "").trim();
                String[] fields = obj.split(",\n");

                String type = "";
                int orderNumber = 0;
                double saleValue = 0;
                LocalDate date = LocalDate.now();

                for (String field : fields) {
                    field = field.trim();
                    if (field.startsWith("\"type\""))
                        type = field.split(":")[1].trim().replace("\"", "");
                    else if (field.startsWith("\"orderNumber\""))
                        orderNumber = Integer.parseInt(field.split(":")[1].trim());
                    else if (field.startsWith("\"saleValue\""))
                        saleValue = Double.parseDouble(field.split(":")[1].trim());
                    else if (field.startsWith("\"date\""))
                        date = LocalDate.parse(field.split("\"date\":")[1].trim().replace("\"", ""));
                }

                Entry entry = new Entry(saleValue, TypeEntry.valueOf(type), orderNumber);
                entry.setDate(date);
                entries.add(entry);
            }

            System.out.println(entries.size() + " lançamento(s) carregado(s).");
        } catch (IOException e) {
            System.out.println("Erro ao carregar: " + e.getMessage());
        }
    }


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
                return true;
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
