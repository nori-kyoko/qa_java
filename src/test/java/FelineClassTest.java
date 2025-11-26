import com.example.Feline;
import org.junit.Test;
import org.junit.experimental.runners.Enclosed;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(Enclosed.class)
public class FelineClassTest {

    @Test
    public void testEatMeat() throws Exception {

        Feline feline = new Feline();
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");

        List<String> actualFood = feline.eatMeat();

        assertEquals(expectedFood, actualFood);
    }

    @Test
    public void testGetFamily() {

        Feline feline = new Feline();

        assertEquals("Кошачьи", feline.getFamily());
    }

    @Test
    public void testGetKittensWithoutParameters() {

        Feline feline = new Feline();

        assertEquals(1, feline.getKittens());
    }

    @RunWith(Parameterized.class)
    public static class GetKittensParameterizedTest {

        private int kittensCount;
        private int expectedResult;

        public GetKittensParameterizedTest(int kittensCount, int expectedResult) {
            this.kittensCount = kittensCount;
            this.expectedResult = expectedResult;
        }

        @Parameterized.Parameters
        public static Collection<Object[]> testData() {
            return Arrays.asList(new Object[][] {
                    {0, 0},
                    {1, 1},
                    {5, 5},
                    {10, 10}
            });
        }

        @Test
        public void testGetKittensWithParameter() {

            Feline feline = new Feline();

            int result = feline.getKittens(kittensCount);

            assertEquals(expectedResult, result);
        }
    }
}