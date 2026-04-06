package org.example;

public class RechargeService {
    private PaymentGateway gateway;

    public RechargeService() {
        this.gateway = new InternalPaymentGateway();
    }
    // Lỗi: muốn sử dụng các phương thức thanh toán khác sẽ phải sửa code do RechargeService phụ thuộc vào InternalPaymentGateway

    public void processRecharge(String username, double amount) {
        gateway.pay(amount);
        System.out.println("Nạp " + amount + " cho " + username);
    }
}