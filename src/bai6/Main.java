package bai6;

import java.util.*;

class Product {
    String name;
    double price;

    Product(String name,double price){
        this.name=name;
        this.price=price;
    }
}

class Order {
    Product product;
    double finalAmount;

    Order(Product product){
        this.product=product;
    }
}

interface DiscountStrategy{
    double apply(double total);
}

interface PaymentMethod{
    void pay(double amount);
}

interface NotificationService{
    void notifyUser(String msg);
}

class WebsiteDiscount implements DiscountStrategy{
    public double apply(double total){
        System.out.println("Áp dụng giảm giá 10% cho đơn hàng website");
        return total*0.9;
    }
}

class WebsitePayment implements PaymentMethod{
    public void pay(double amount){
        System.out.println("Xử lý thanh toán thẻ tín dụng qua cổng thanh toán online");
    }
}

class WebsiteNotification implements NotificationService{
    public void notifyUser(String msg){
        System.out.println("Gửi email xác nhận");
    }
}

class MobileDiscount implements DiscountStrategy{
    public double apply(double total){
        System.out.println("Áp dụng giảm giá 15% cho lần đầu");
        return total*0.85;
    }
}

class MobilePayment implements PaymentMethod{
    public void pay(double amount){
        System.out.println("Xử lý thanh toán MoMo tích hợp");
    }
}

class MobileNotification implements NotificationService{
    public void notifyUser(String msg){
        System.out.println("Gửi push notification: "+msg);
    }
}

class POSDiscount implements DiscountStrategy{
    public double apply(double total){
        System.out.println("Giảm 5% cho thành viên tại cửa hàng");
        return total*0.95;
    }
}

class POSPayment implements PaymentMethod{
    public void pay(double amount){
        System.out.println("Thanh toán tiền mặt tại quầy");
    }
}

class POSNotification implements NotificationService{
    public void notifyUser(String msg){
        System.out.println("In hóa đơn giấy tại cửa hàng");
    }
}

interface SalesChannelFactory{
    DiscountStrategy createDiscount();
    PaymentMethod createPayment();
    NotificationService createNotification();
}

class WebsiteFactory implements SalesChannelFactory{
    public DiscountStrategy createDiscount(){return new WebsiteDiscount();}
    public PaymentMethod createPayment(){return new WebsitePayment();}
    public NotificationService createNotification(){return new WebsiteNotification();}
}

class MobileFactory implements SalesChannelFactory{
    public DiscountStrategy createDiscount(){return new MobileDiscount();}
    public PaymentMethod createPayment(){return new MobilePayment();}
    public NotificationService createNotification(){return new MobileNotification();}
}

class POSFactory implements SalesChannelFactory{
    public DiscountStrategy createDiscount(){return new POSDiscount();}
    public PaymentMethod createPayment(){return new POSPayment();}
    public NotificationService createNotification(){return new POSNotification();}
}

class OrderService{

    DiscountStrategy discount;
    PaymentMethod payment;
    NotificationService notify;

    OrderService(SalesChannelFactory factory){
        discount=factory.createDiscount();
        payment=factory.createPayment();
        notify=factory.createNotification();
    }

    void processOrder(Order order){
        double total=order.product.price;
        double finalAmount=discount.apply(total);
        payment.pay(finalAmount);
        notify.notifyUser("Đơn hàng thành công");
        order.finalAmount=finalAmount;
        System.out.println("Thanh toán: "+finalAmount);
    }
}

public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("1.Website  2.Mobile App  3.POS");
        int choice=sc.nextInt();
        SalesChannelFactory factory=null;
        if(choice==1){
            System.out.println("Bạn đã chọn kênh Website");
            factory=new WebsiteFactory();
        }

        if(choice==2){
            System.out.println("Bạn đã chọn kênh Mobile App");
            factory=new MobileFactory();
        }

        if(choice==3){
            System.out.println("Bạn đã chọn kênh POS");
            factory=new POSFactory();
        }
        Product product=new Product("Laptop",15000000);
        Order order=new Order(product);
        OrderService service=new OrderService(factory);
        service.processOrder(order);
    }
}