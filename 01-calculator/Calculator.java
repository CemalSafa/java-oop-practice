import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;


public class Calculator {

    private double lastResult;
    private ArrayList<String> history = new ArrayList<>();


    public double add(double a, double b) {
        lastResult = a + b;
        history.add(a + " + " + b + " = " + lastResult);
        return lastResult;
    }

    public double power(double a, double b) {
        lastResult = Math.pow(a, b);
        history.add(a + " * " + b + " = " + lastResult);
        return lastResult;

    }

    public double subtract(double a, double b) {
        lastResult = a - b;
        history.add(a + " - " + b + " = " + lastResult);
        return lastResult;


    }

    public double multiply(double a, double b) {
        lastResult = a * b;
        history.add(a + " * " + b + " = " + lastResult);
        return lastResult;

    }

    public double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Hata: Sıfıra bölünmez!");
        }
        lastResult = a / b;
        history.add(a + " / " + b + " = " + lastResult);
        return lastResult;
    }

    public double mod(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Hata: Sıfıra bölünmez!");

        }
        lastResult = a % b;
        history.add(a + " % " + b + " = " + lastResult);
        return lastResult;
    }

    public double squareRoot(double x) {
        if (x < 0) {
            throw new IllegalArgumentException("Hata: Karekök içi sıfırdan küçük olamaz");
        }
        lastResult = Math.sqrt(x);
        history.add("√" + x + " = " + lastResult);
        return lastResult;
    }

    public double getLastResult() {
        return lastResult;
    }

    public ArrayList<String> getHistory() {
        return history;
    }
    public void saveHistoryToFile(String fileName) {
        if (history.isEmpty()) {
            throw new IllegalStateException("Kaydedilecek işlem geçmişi yok!");
        }

        try (FileWriter writer = new FileWriter(fileName)) {
            for (String record : history) {
                writer.write(record + "\n");
            }
        } catch (IOException e) {
            System.out.println("Dosya yazma hatası: " + e.getMessage());
        }
    }
}
