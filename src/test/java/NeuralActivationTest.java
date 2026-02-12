import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class NeuralActivationTest {
    NeuralActivation n = new NeuralActivation();

    @ParameterizedTest
    @CsvSource({
        "NaN, 0.01, 1.0, 0.0",
        "-2.0, 0.01, 1.0, -0.02",
        "-200.0, 0.01, 1.0, -1.0",
        "0.8, 0.01, 1.0, 0.8",
        "5.0, 0.01, 1.0, 1.0"
    })
    void process_cases(double x, double alpha, double limit, double expected) {
        assertEquals(expected, n.process(x, alpha, limit), 1e-9);
    }
    
}
