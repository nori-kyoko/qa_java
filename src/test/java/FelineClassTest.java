import com.example.Animal;
import com.example.Feline;
import org.junit.Test;
import org.junit.experimental.runners.Enclosed;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

@RunWith(Enclosed.class)
public class FelineClassTest {

    public static class FelineBaseTest {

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

        @Test
        public void testGetFoodForHerbivore() throws Exception {
            Feline feline = new Feline();  // Тестируем через Feline, а не Animal
            List<String> expectedFood = List.of("Трава", "Различные растения");

            List<String> actualFood = feline.getFood("Травоядное");

            assertEquals(expectedFood, actualFood);
        }

        @Test
        public void testGetFoodForPredator() throws Exception {
            Feline feline = new Feline();  // Тестируем через Feline, а не Animal
            List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");

            List<String> actualFood = feline.getFood("Хищник");

            assertEquals(expectedFood, actualFood);
        }

        @Test
        public void testGetFoodThrowsExceptionForUnknownAnimalKind() {
            Feline feline = new Feline();  // Тестируем через Feline, а не Animal

            Exception exception = assertThrows(Exception.class, () -> {
                feline.getFood("Неизвестный");
            });

            assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник",
                    exception.getMessage());
        }
    }

    @RunWith(Parameterized.class)
    public static class GetKittensParameterizedTest {

        private int kittensCount;
        private int expectedResult;

        public GetKittensParameterizedTest(int kittensCount, int expectedResult) {
            this.kittensCount = kittensCount;
            this.expectedResult = expectedResult;
        }

        @Parameterized.Parameters(name = "Тестовые данные: {0} {1} {5} {10}")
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