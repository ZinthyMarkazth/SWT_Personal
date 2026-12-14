import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class bmiTest {

    @Test 
    public void testBM01() {
        assertEquals(expecteds: 62.4, actuals: bmi.calculateBMI(150, 155),delta:0.1);
    
    }
}
