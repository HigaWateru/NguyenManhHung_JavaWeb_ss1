package org.example;

@Service
public class OrderFoodService {

    private final InventoryRepo inventoryRepo;
    private final AccountRepo accountRepo;

    public OrderFoodService(InventoryRepo inventoryRepo, AccountRepo accountRepo) {
        this.inventoryRepo = inventoryRepo;
        this.accountRepo = accountRepo;
    }

    public String orderFood(String username, String foodName, int quantity) {
        int stock = inventoryRepo.getStock(foodName);

        if (stock < quantity) return "Món ăn đã hết";

        double price = 20000;
        double total = price * quantity;
        double balance = accountRepo.getBalance(username);

        if (balance < total) return "Số dư không đủ";
        inventoryRepo.decreaseStock(foodName, quantity);
        accountRepo.deductBalance(username, total);

        return "Đặt món thành công: " + foodName + " x" + quantity;
    }
}

/*
* input: username, foodName, quantity
* output:
*   Thành công: Đặt món thành công: mì xào bò x2
*   Thất bại: Món ăn đã hết / Số dư không đủ
*
* Start
* Nhận request
* Check stock -> không đủ -> Món ăn đã hết
* Tính tiền
* Check price -> không đủ -> Số dư không đủ
* Trừ kho
* Trừ tiền
* End
* */