import com.example.Feline;
import com.example.Lion;
import com.example.LionAlex;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

@RunWith(MockitoJUnitRunner.class)
public class LionAlexClassTest {

    @Mock
    private Feline felineMock;


    @Test
    public void testAlexIsMale() throws Exception {
        LionAlex alex = new LionAlex(felineMock);
        assertTrue("Алекс должен быть самцом", alex.doesHaveMane());
    }

    @Test
    public void testGetFriendsReturnsThreeFriends() throws Exception {
        LionAlex alex = new LionAlex(felineMock);
        List<String> friends = alex.getFriends();

        assertEquals("У Алекса должно быть 3 друга", 3, friends.size());
    }

    @Test
    public void testGetFriendsIncludesMarty() throws Exception {
        LionAlex alex = new LionAlex(felineMock);
        List<String> friends = alex.getFriends();

        assertTrue("Друзья должны включать зебру Марти", friends.contains("Марти"));
    }

    @Test
    public void testGetFriendsIncludesGloria() throws Exception {
        LionAlex alex = new LionAlex(felineMock);
        List<String> friends = alex.getFriends();

        assertTrue("Друзья должны включать бегемотиху Глорию", friends.contains("Глория"));
    }

    @Test
    public void testGetFriendsIncludesMelman() throws Exception {
        LionAlex alex = new LionAlex(felineMock);
        List<String> friends = alex.getFriends();

        assertTrue("Друзья должны включать жирафа Мелмана", friends.contains("Мелман"));
    }

    @Test
    public void testGetPlaceOfLiving() throws Exception {
        LionAlex alex = new LionAlex(felineMock);
        assertEquals("Алекс должен жить в Нью-Йоркском зоопарке",
                "Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    @Test
    public void testGetKittensReturnsZero() throws Exception {
        LionAlex alex = new LionAlex(felineMock);
        assertEquals("У Алекса не должно быть котят", 0, alex.getKittens());
    }

    @Test
    public void testAlexHasMane() throws Exception {
        LionAlex alex = new LionAlex(felineMock);
        assertTrue("Алекс должен иметь гриву", alex.doesHaveMane());
    }
}
