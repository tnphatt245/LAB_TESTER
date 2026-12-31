package fpoly;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppTest {
    private final App app = new App();

    @ParameterizedTest(name = "isEvenNumber({0}) phai tra ve true")
//    @ValueSource(ints = {2, 4})
//    @ValueSource(ints = {2, 3})
    @ValueSource(ints = {0, -6})
    public void testIsEvenNumber(int number) {
        assertTrue(app.isEvenNumber(number));
    }
}