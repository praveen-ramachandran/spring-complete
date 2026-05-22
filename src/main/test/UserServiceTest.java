import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.test.context.ContextConfiguration;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@ContextConfiguration(classes = {AppConfig.class}) // Your Spring configuration class
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Before
    public void setup() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testGetUser() {
        // Arrange
        Long userId = 1L;
        User mockUser = new User(userId, "John Doe");
        when(userRepository.findUserById(userId)).thenReturn(mockUser);

        // Act
        User result = userService.getUser(userId);

        // Assert
        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        verify(userRepository).findUserById(userId);
    }
}
