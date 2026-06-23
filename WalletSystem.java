import java.util.Scanner;
public class WalletSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- GIAO DỊCH NẠP TIỀN ---");
        // BUG 1: Khách hàng có 2.147 tỷ, nạp thêm 1 triệu
        long currentBalance = 2147000000L;
        System.out.print("Nhập số tiền nạp thêm: ");
        long depositAmount = scanner.nextLong();
        // Toán tử + ở đây sẽ gây ra thảm họa
        long newBalance = currentBalance + depositAmount; 
        System.out.println("Số dư sau khi nạp: " + newBalance + " VNĐ");

        System.out.println("\n--- THỐNG KÊ CHI TIÊU ---");
        // BUG 2: Người dùng mới tinh, chưa từng chi tiêu
        int totalSpent = 500000;
        int transactionCount = 2; 
        
        // Chương trình sẽ chết (crash) ngay tại dòng này
        int averageSpent = (transactionCount == 0) ? 0 : (totalSpent / transactionCount); 
        System.out.println("Chi tiêu trung bình mỗi giao dịch: " + averageSpent + " VNĐ");
    }
}