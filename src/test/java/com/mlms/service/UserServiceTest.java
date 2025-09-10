import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.mlms.dao.UserDAO;
import com.mlms.model.User;
import com.mlms.service.UserService;

public class UserServiceTest {

    @InjectMocks
    private UserService userService;

    @Mock
    private UserDAO userDAO;

    private User user;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User();
        user.setUser_id(1);
        user.setUsername("testUser");
        user.setPassword("password");
        user.setRole("CUSTOMER");
    }

    @Test
    public void testRegisterUser() {
        when(userDAO.save(any(User.class))).thenReturn(user);
        User registeredUser = userService.registerUser(user);
        assertNotNull(registeredUser);
        assertEquals("testUser", registeredUser.getUsername());
    }

    @Test
    public void testAuthenticateUser() {
        when(userDAO.findByUsername("testUser")).thenReturn(user);
        User authenticatedUser = userService.authenticateUser("testUser", "password");
        assertNotNull(authenticatedUser);
        assertEquals("testUser", authenticatedUser.getUsername());
    }

    @Test
    public void testAuthenticateUser_InvalidPassword() {
        when(userDAO.findByUsername("testUser")).thenReturn(user);
        User authenticatedUser = userService.authenticateUser("testUser", "wrongPassword");
        assertNull(authenticatedUser);
    }

    @Test
    public void testGetUserById() {
        when(userDAO.findById(1)).thenReturn(user);
        User foundUser = userService.getUserById(1);
        assertNotNull(foundUser);
        assertEquals(1, foundUser.getUser_id());
    }
}