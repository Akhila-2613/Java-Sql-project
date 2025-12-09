package pack1;

public class BillCalculator {
    public static double calculateBill(int units) {
        double amount = 0;
        if (units <= 100) amount = units * 5;
        else if (units <= 200) amount = 100 * 5 + (units - 100) * 7;
        else if (units <= 300) amount = 100 * 5 + 100 * 7 + (units - 200) * 10;
        else amount = 100 * 5 + 100 * 7 + 100 * 10 + (units - 300) * 15;
        return amount;
    }
}
