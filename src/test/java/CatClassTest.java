import com.example.Cat;
import com.example.Feline;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class CatClassTest {

    @Mock
    private Feline felineMock;
    private Cat cat;

    @Test
    public void getSoundReturnsMeow() {
        cat = new Cat(felineMock);
        assertEquals("Кошка должна говорить - Мяу", cat.getSound());
    }

    @Test
    public void getFoodReturnCorrectFood() throws Exception {
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        when(felineMock.eatMeat()).thenReturn(expectedFood);

        cat = new Cat(felineMock);
        List<String> actualFood = cat.getFood();

        assertEquals(expectedFood, actualFood);
    }

    @Test
    public void getFoodCallsEatMeatMethod() throws Exception {
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        when(felineMock.eatMeat()).thenReturn(expectedFood);

        cat = new Cat(felineMock);
        cat.getFood();

        verify(felineMock).eatMeat();
    }
}