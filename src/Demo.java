import java.util.Random;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] results = {
                "Viet Nam 1 - 0 Thai Lan",
                "Viet Nam 2 - 0 Thai Lan",
                "Viet Nam 3 - 0 Thai Lan",
                "Viet Nam 4 - 0 Thai Lan",
                "Viet Nam 1 - 1 Thai Lan",
                "Viet Nam 2 - 1 Thai Lan",
                "Viet Nam 3 - 1 Thai Lan",
                "Viet Nam 4 - 1 Thai Lan",
                "Viet Nam 2 - 2 Thai Lan",
                "Viet Nam 3 - 2 Thai Lan",
                "Viet Nam 3 - 3 Thai Lan",
                "Viet Nam 4 - 2 Thai Lan",
                "Viet Nam 4 - 3 Thai Lan",
                "Viet Nam 0 - 0 Thai Lan"
        };

        System.out.println("==============================================");
        System.out.println("      SIÊU MÁY TÍNH A2ZTESTING");
        System.out.println("==============================================");
        System.out.println("Dự đoán trận đấu:");
        System.out.println("Viet Nam 🇻🇳 vs Thai Lan 🇹🇭");
        System.out.println("20h00 - 26/08/2026");
        System.out.println("Sân vận động Quốc gia Mỹ Đình");
        System.out.println();

        System.out.println("Danh sách kết quả:");

        for (int i = 0; i < results.length; i++) {
            System.out.println((i + 1) + ". " + results[i]);
        }

        System.out.println();
        System.out.println("Hãy chọn số thứ tự kết quả bạn dự đoán.");

        while (true) {

            System.out.print("\n👉 Nhập số bạn dự đoán (1-" + results.length + "): ");

            int userChoice;

            try {
                userChoice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Vui lòng nhập một số từ 1 đến "
                        + results.length + "!");
                continue;
            }

            if (userChoice < 1 || userChoice > results.length) {
                System.out.println("⚠️ Số không hợp lệ! Vui lòng chọn từ 1 đến "
                        + results.length + ".");
                continue;
            }

            // Random kết quả từ 1 -> 13
            int randomNumber = random.nextInt(results.length) + 1;

            String predictedResult = results[userChoice - 1];
            String a2zResult = results[randomNumber - 1];

            System.out.println("\n----------------------------------------------");
            System.out.println("Bạn dự đoán: " + predictedResult);
            System.out.println("Siêu máy tính A2ZTesting dự đoán: " + a2zResult);
            System.out.println("----------------------------------------------");

            if (userChoice == randomNumber) {

                System.out.println();
                System.out.println("🎉🎉🎉 CHÚC MỪNG! 🎉🎉🎉");
                System.out.println();
                System.out.println("Chúc mừng bạn đã đoán đúng kết quả");
                System.out.println("với siêu máy tính A2ZTesting.");
                System.out.println();
                System.out.println("🇻🇳 Chúc tuyển Việt Nam vô địch tối nay");
                System.out.println("trên Sân vận động Quốc gia Mỹ Đình! 🏆");
                System.out.println();

                break;

            } else {

                System.out.println();
                System.out.println("❌ Bạn đã dự đoán sai !");
                System.out.println("🔮 Hãy thử lại với một dự đoán khác nhé!");

            }
        }

        scanner.close();
    }
}
