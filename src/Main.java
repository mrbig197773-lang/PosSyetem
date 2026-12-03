import sale.SaleRecord;

public class Main {
    public static void main(String[] args) {

        SaleRecord record = new SaleRecord(
            "콜라 2개", 4000, 400, 3600, "카드결제"
        );

        System.out.println(record.getSaleTime());
        System.out.println(record.getItemDetails());
        System.out.println(record.getSubtotal());
        System.out.println(record.getDiscountAmount());
        System.out.println(record.getFinalAmount());
        System.out.println(record.getPaymentMethod());
    }
}