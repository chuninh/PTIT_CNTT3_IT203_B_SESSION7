package bai5;

import java.util.*;

class Product {
    String id;
    String name;
    double price;
    String category;

    Product(String id, String name, double price, String category) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }
}

class Customer {
    String name;
    String email;
    String phone;

    Customer(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }
}

class OrderItem {
    Product product;
    int quantity;

    OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    double getTotal() {
        return product.price * quantity;
    }
}

class Order {
    String id;
    Customer customer;
    List<OrderItem> items = new ArrayList<>();
    double finalAmount;

    Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
    }

    void addItem(OrderItem item) {
        items.add(item);
    }

    double getTotal() {
        double total = 0;
        for (OrderItem i : items) {
            total += i.getTotal();
        }
        return total;
    }
}

interface DiscountStrategy {
    double applyDiscount(double total);
}

class PercentageDiscount implements DiscountStrategy {
    double percent;

    PercentageDiscount(double percent) {
        this.percent = percent;
    }

    public double applyDiscount(double total) {
        return total - total * percent / 100;
    }
}

class FixedDiscount implements DiscountStrategy {
    double amount;

    FixedDiscount(double amount) {
        this.amount = amount;
    }

    public double applyDiscount(double total) {
        return total - amount;
    }
}

class HolidayDiscount implements DiscountStrategy {
    public double applyDiscount(double total) {
        return total - total * 0.15;
    }
}

interface PaymentMethod {
    void pay(double amount);
}

class CODPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Thanh toán COD: " + amount);
    }
}

class CreditCardPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Thanh toán thẻ tín dụng: " + amount);
    }
}

class MomoPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Thanh toán MoMo: " + amount);
    }
}

class VNPayPayment implements PaymentMethod {
    public void pay(double amount) {
        System.out.println("Thanh toán VNPay: " + amount);
    }
}

interface OrderRepository {
    void save(Order order);
    List<Order> findAll();
}

class FileOrderRepository implements OrderRepository {
    List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Đã lưu đơn hàng " + order.id);
    }

    public List<Order> findAll() {
        return orders;
    }
}

class DatabaseOrderRepository implements OrderRepository {
    List<Order> orders = new ArrayList<>();

    public void save(Order order) {
        orders.add(order);
        System.out.println("Lưu đơn hàng vào database: " + order.id);
    }

    public List<Order> findAll() {
        return orders;
    }
}

interface NotificationService {
    void send(String message, String receiver);
}

class EmailNotification implements NotificationService {
    public void send(String message, String receiver) {
        System.out.println("Đã gửi email xác nhận");
    }
}

class SMSNotification implements NotificationService {
    public void send(String message, String receiver) {
        System.out.println("Gửi SMS: " + message);
    }
}

class OrderService {
    OrderRepository repository;
    NotificationService notification;

    OrderService(OrderRepository repository, NotificationService notification) {
        this.repository = repository;
        this.notification = notification;
    }

    void createOrder(Order order, DiscountStrategy discount, PaymentMethod payment) {

        double total = order.getTotal();

        double finalAmount = discount.applyDiscount(total);

        order.finalAmount = finalAmount;

        payment.pay(finalAmount);

        repository.save(order);

        notification.send("Đơn hàng " + order.id + " đã được tạo", order.customer.email);
    }

    List<Order> getOrders() {
        return repository.findAll();
    }
}

class InvoiceGenerator {

    void print(Order order) {

        System.out.println("=== HÓA ĐƠN ===");
        System.out.println("Khách: " + order.customer.name);

        for (OrderItem item : order.items) {

            System.out.println(
                    item.product.name
                            + " - Số lượng: " + item.quantity
                            + " - Đơn giá: " + item.product.price
                            + " - Thành tiền: " + item.getTotal()
            );
        }

        System.out.println("Cần thanh toán: " + order.finalAmount);
    }
}

public class bai5 {

    static List<Product> products = new ArrayList<>();
    static List<Customer> customers = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        OrderRepository repo = new FileOrderRepository();
        NotificationService notify = new EmailNotification();

        OrderService service = new OrderService(repo, notify);

        while (true) {

            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Thêm khách hàng");
            System.out.println("3. Tạo đơn hàng");
            System.out.println("4. Xem đơn hàng");
            System.out.println("5. Tính doanh thu");
            System.out.println("0. Thoát");

            int choice = sc.nextInt();

            if (choice == 1) {

                Product p = new Product("SP01", "Laptop", 15000000, "Điện tử");

                products.add(p);

                System.out.println("Đã thêm sản phẩm SP01");
            }

            if (choice == 2) {

                Customer c = new Customer("Nguyễn Văn A", "a@example.com", "0123456789");

                customers.add(c);

                System.out.println("Đã thêm khách hàng");
            }

            if (choice == 3) {

                Customer cus = customers.get(0);

                Order order = new Order("ORD001", cus);

                order.addItem(new OrderItem(products.get(0), 1));

                DiscountStrategy discount = new PercentageDiscount(10);

                PaymentMethod payment = new CreditCardPayment();

                service.createOrder(order, discount, payment);

                new InvoiceGenerator().print(order);
            }

            if (choice == 4) {

                for (Order o : service.getOrders()) {

                    System.out.println(o.id + " - " + o.customer.name + " - " + o.finalAmount);
                }
            }

            if (choice == 5) {

                double revenue = 0;

                for (Order o : service.getOrders()) {
                    revenue += o.finalAmount;
                }

                System.out.println("Tổng doanh thu: " + revenue);
            }

            if (choice == 0) {
                break;
            }
        }
    }
}