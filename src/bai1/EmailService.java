package bai1;

public class EmailService {

    public void sendOrderConfirmation(Order order) {

        String email = order.getCustomer().getEmail();

        System.out.println("Đã gửi email đến " + email +
                ": Đơn hàng " + order.getOrderId() + " đã được tạo");
    }
}
