import com.example.Feline;
import com.example.Lion;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class LionNonParameterizedTest {

    @Mock
    private Feline felineMock;

    @Before
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetFoodReturnsCorrectFood() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(felineMock.eatMeat()).thenReturn(expectedFood);
        when(felineMock.getKittens()).thenReturn(1);

        Lion lion = new Lion("Самец", felineMock); // Фиксированный пол
        List<String> actualFood = lion.getFood();

        assertEquals(expectedFood, actualFood);
    }

    @Test
    public void testGetFoodCallsEatMeatMethod() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(felineMock.eatMeat()).thenReturn(expectedFood);
        when(felineMock.getKittens()).thenReturn(1);

        Lion lion = new Lion("Самец", felineMock); // Фиксированный пол
        lion.getFood();

        verify(felineMock, times(1)).eatMeat();
    }

    @Test
    public void getKittensCallsGetKittensMethod() throws Exception {
        when(felineMock.getKittens()).thenReturn(1);
        when(felineMock.eatMeat()).thenReturn(List.of("Животные", "Птицы", "Рыба"));

        Lion lion = new Lion("Самка", felineMock); // Фиксированный пол
        lion.getKittens();

        verify(felineMock, times(1)).getKittens();
    }

    @Test
    public void testInvalidSexThrowsException() {
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion("Неизвестный", felineMock);
        });

        assertEquals("Используйте допустимые значения пола животного - самец или самка",
                exception.getMessage());
    }
}