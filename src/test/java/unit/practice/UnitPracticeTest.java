package unit.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UnitPracticeTest {


    @Test
    void shouldCalculateFeeCorrectly() {

        UnitPractice service = new UnitPractice();

        int result = service.calculateFee(100);

        assertEquals(200, result);
    }


    @Test
    void shouldReturnZeroWhenAmountZero() {

        UnitPractice service = new UnitPractice();

        int result = service.calculateFee(0);

        assertEquals(0, result);
    }

    @Test
    void shouldThrowExceptionWhenAmountNegative() {

        UnitPractice service = new UnitPractice();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.calculateFee(-5)
        );
    }


}
