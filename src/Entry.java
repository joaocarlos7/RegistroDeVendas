import java.time.LocalDate;

public class Entry {

    private TypeEntry type;
    private int orderNumber;
    private double saleValue;
    private LocalDate date;

    public Entry(double saleValue, TypeEntry type, int orderNumber) {
        this.saleValue = saleValue;
        this.type = type;
        this.orderNumber = orderNumber;

        date = LocalDate.now();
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }


}


