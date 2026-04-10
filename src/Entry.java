import java.time.LocalDate;

public class Entry {

    private static int id;
    private LocalDate data;
    private static double amount;
    private TypeEntry type;
    private int orderNumber;
    private double saleValue;

    public Entry(double saleValue, TypeEntry type, int orderNumber) {
        this.data = LocalDate.now();
        this.saleValue = saleValue;
        this.type = type;
        this.orderNumber = orderNumber;
        setId(getId() + 1);
        setAmount(getAmount() + saleValue);

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public TypeEntry getType() {
        return type;
    }

    public void setType(TypeEntry type) {
        this.type = type;
    }

    public int getOrderNumber() { return orderNumber; }

    public void setOrderNumber(int number) {
        this.orderNumber = number;
    }

    public double getSaleValue() {
        return saleValue;
    }
}


