import com.example.Feline;
import com.example.Lion;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import static org.mockito.Mockito.*;

@RunWith(Parameterized.class)
public class LionClassTest {

    @Mock
    private Feline felineMock;

    private String sex;
    private boolean expectedHasMane;

    public LionClassTest(String sex, boolean expectedHasMane) {
        this.sex = sex;
        this.expectedHasMane = expectedHasMane;
        MockitoAnnotations.openMocks(this);
    }

    @Parameterized.Parameters
    public static Collection<Object[]> testData() {
        return Arrays.asList(new Object[][]{
                {"Самец", true},
                {"Самка", false}
        });
    }

    @Test
    public void doesHaveManeTest() throws Exception {

        when(felineMock.getKittens()).thenReturn(1);
        when(felineMock.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion(sex, felineMock);

        assertEquals(expectedHasMane, lion.doesHaveMane());
    }

    @Test
    public void getKittensTest() throws Exception {
        int expectedKittens = 1;
        when(felineMock.getKittens()).thenReturn(expectedKittens);
        when(felineMock.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion(sex, felineMock);
        int actualKittens = lion.getKittens();

        assertEquals(expectedKittens, actualKittens);  // Только проверка результата
    }

    @Test
    public void getKittensCallsGetKittensMethod() throws Exception {
        when(felineMock.getKittens()).thenReturn(1);
        when(felineMock.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion(sex, felineMock);
        lion.getKittens();

        verify(felineMock, times(1)).getKittens();  // Только проверка взаимодействия
    }

    @Test
    public void testGetFoodReturnsCorrectFood() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(felineMock.eatMeat()).thenReturn(expectedFood);
        when(felineMock.getKittens()).thenReturn(1);

        Lion lion = new Lion(sex, felineMock);
        List<String> actualFood = lion.getFood();

        assertEquals(expectedFood, actualFood);
    }

    @Test
    public void testGetFoodCallsEatMeatMethod() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(felineMock.eatMeat()).thenReturn(expectedFood);
        when(felineMock.getKittens()).thenReturn(1);

        Lion lion = new Lion(sex, felineMock);
        lion.getFood();

        verify(felineMock, times(1)).eatMeat();
    }

    @Test
    public void testInvalidSexThrowsException() {
        try {
            new Lion("Неизвестный", felineMock);
            fail("Должно было быть выброшено исключение");
        } catch (Exception e) {
            assertEquals("Используйте допустимые значения пола животного - самец или самка",
                    e.getMessage());
        }
    }
}
