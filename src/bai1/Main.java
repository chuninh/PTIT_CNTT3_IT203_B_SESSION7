package bai1;

public class Main {

    public static void main(String[] args) {
        Product p1 = new Product("SP01", "Laptop", 15000000);
        Product p2 = new Product("SP02", "Chuột", 300000);

        Customer customer = new Customer(
                "Nguyễn Văn A",
                "a@example.com",
                "Hà Nội"
        );

        Order order = new Order("ORD001", customer);

        order.addProduct(p1, 1);
        order.addProduct(p2, 2);

        System.out.println("Đơn hàng ORD001 được tạo");

        System.out.println("Tính tổng tiền");

        OrderCalculator calculator = new OrderCalculator();
        double total = calculator.calculateTotal(order);

        System.out.println("Tổng tiền: " + (int) total);

        System.out.println("Lưu đơn hàng");

        OrderRepository repository = new OrderRepository();
        repository.save(order);

        System.out.println("Gửi email xác nhận");

        EmailService emailService = new EmailService();
        emailService.sendOrderConfirmation(order);
    }
}
