import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();

        while (true) {
            printMenu();

            try {
                System.out.print("Seçiminiz: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                if (choice == 0) {
                    System.out.println("Güle güle!");
                    break;
                }

                if (choice == 7) {
                    System.out.print("Sayı: ");
                    double x = scanner.nextDouble();
                    System.out.println("Sonuç: " + calculator.squareRoot(x));
                    System.out.println();
                    continue;
                }

                if (choice == 8) {
                    System.out.println("Son sonuç: " + calculator.getLastResult());
                    System.out.println();
                    continue;
                }

                if (choice == 9) {
                    showHistory(calculator);
                    System.out.println();
                    continue;
                }

                if (choice == 10) {
                    calculator.saveHistoryToFile("gecmis.txt");
                    System.out.println("Geçmiş 'gecmis.txt' dosyasına kaydedildi!");
                    System.out.println();
                    continue;
                }

                if (choice < 1 || choice > 10) {
                    System.out.println("Geçersiz seçim!");
                    System.out.println();
                    continue;
                }

                System.out.print("Birinci sayı: ");
                double a = scanner.nextDouble();
                System.out.print("İkinci sayı: ");
                double b = scanner.nextDouble();

                switch (choice) {
                    case 1 -> System.out.println("Sonuç: " + calculator.add(a, b));
                    case 2 -> System.out.println("Sonuç: " + calculator.subtract(a, b));
                    case 3 -> System.out.println("Sonuç: " + calculator.multiply(a, b));
                    case 4 -> System.out.println("Sonuç: " + calculator.divide(a, b));
                    case 5 -> System.out.println("Sonuç: " + calculator.power(a, b));
                    case 6 -> System.out.println("Sonuç: " + calculator.mod(a, b));
                }

                System.out.println();

            } catch (InputMismatchException e) {
                System.out.println("Lütfen sayı gir!");
                System.out.println();
                scanner.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                System.out.println();
            } catch (IllegalStateException e) {
                System.out.println(e.getMessage());
                System.out.println();
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== Hesap Makinesi ===");
        System.out.println("1. Toplama");
        System.out.println("2. Çıkarma");
        System.out.println("3. Çarpma");
        System.out.println("4. Bölme");
        System.out.println("5. Üs alma");
        System.out.println("6. Mod alma");
        System.out.println("7. Karekök alma");
        System.out.println("8. Son sonucu göster");
        System.out.println("9. İşlem geçmişini göster");
        System.out.println("10. Geçmişi dosyaya kaydet");
        System.out.println("0. Çıkış");
    }

    private static void showHistory(Calculator calculator) {
        ArrayList<String> history = calculator.getHistory();

        if (history.isEmpty()) {
            System.out.println("Henüz hiç işlem yapılmadı.");
        } else {
            System.out.println("--- İşlem Geçmişi ---");
            for (String record : history) {
                System.out.println(record);
            }
        }
    }
}


