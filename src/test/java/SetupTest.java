import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

public class SetupTest {

    @Test
    void SETUP_01_CheckJUnitAndAssertJ() {
        // Arrange
        int a = 2;
        int b = 3;

        // Act
        int result = a + b;

        // Assert
        assertThat(result).isEqualTo(5);
    }
}
