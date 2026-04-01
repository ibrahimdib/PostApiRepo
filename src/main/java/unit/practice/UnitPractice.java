package unit.practice;

public class UnitPractice {


    public int calculateFee(int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        if (amount == 0) {
            return 0;
        }
        return amount * 2;
    }
}
