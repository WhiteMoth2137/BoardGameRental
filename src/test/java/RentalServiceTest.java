import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

class RentalServiceTest {
    private RentalService service;

    @BeforeEach
    void setUp() {
        // Przed każdym testem tworzymy nową, czystą instancję serwisu
        service = new RentalService();
    }

    // --- TESTY FUNKCJI 1: addGame (Dodawanie gier) ---
    @Test
    void testAddGame_Correct() {
        assertTrue(service.addGame(new BoardGame(1, "Catan", 4, 15.0)));
    }
    @Test
    void testAddGame_NegativePrice() {
        assertFalse(service.addGame(new BoardGame(2, "Dixit", 6, -5.0)));
    }
    @Test
    void testAddGame_EmptyTitle() {
        assertFalse(service.addGame(new BoardGame(3, "", 5, 10.0)));
    }
    @Test
    void testAddGame_Null() {
        assertFalse(service.addGame(null));
    }

    // --- TESTY FUNKCJI 2: registerUser (Rejestracja użytkowników) ---
    @Test
    void testRegisterUser_Correct() {
        assertTrue(service.registerUser(101));
    }
    @Test
    void testRegisterUser_Duplicate() {
        service.registerUser(101);
        assertFalse(service.registerUser(101)); // Drugi raz to samo ID powinno zwrócić false
    }
    @Test
    void testRegisterUser_NegativeID() {
        assertFalse(service.registerUser(-1));
    }
    @Test
    void testRegisterUser_ZeroID() {
        assertFalse(service.registerUser(0));
    }

    // --- TESTY FUNKCJI 3: rentGame (Wypożyczanie gier) ---
    @Test
    void testRentGame_Success() {
        service.addGame(new BoardGame(1, "Catan", 4, 15.0));
        service.registerUser(101);
        assertTrue(service.rentGame(1, 101));
    }
    @Test
    void testRentGame_NoUser() {
        service.addGame(new BoardGame(1, "Catan", 4, 15.0));
        assertFalse(service.rentGame(1, 999)); // Użytkownik 999 nie istnieje
    }
    @Test
    void testRentGame_AlreadyRented() {
        service.addGame(new BoardGame(1, "Catan", 4, 15.0));
        service.registerUser(101);
        service.rentGame(1, 101); // Pierwsze wypożyczenie
        assertFalse(service.rentGame(1, 101)); // Próba wypożyczenia zajętej gry
    }
    @Test
    void testRentGame_GameNotFound() {
        service.registerUser(101);
        assertFalse(service.rentGame(404, 101)); // Gra 404 nie istnieje
    }

    // --- TESTY FUNKCJI 4: calculateCost (Kalkulacja kosztów i rabaty) ---
    @Test
    void testCalculateCost_Standard() {
        // 3 dni * 10 zł = 30 zł
        assertEquals(30.0, service.calculateCost(3, 10.0));
    }
    @Test
    void testCalculateCost_WithDiscount() {
        // 10 dni * 10 zł = 100 zł -> Rabat 15% = 85 zł
        assertEquals(85.0, service.calculateCost(10, 10.0));
    }
    @Test
    void testCalculateCost_ZeroDays() {
        assertEquals(0.0, service.calculateCost(0, 10.0));
    }
    @Test
    void testCalculateCost_NegativeDays() {
        assertEquals(0.0, service.calculateCost(-5, 10.0));
    }

    // --- TESTY FUNKCJI 5: findGamesByPlayers (Wyszukiwanie gier) ---
    @Test
    void testFindGames_Found() {
        service.addGame(new BoardGame(1, "Catan", 4, 15.0));
        List<BoardGame> results = service.findGamesByPlayers(3);
        assertFalse(results.isEmpty());
    }
    @Test
    void testFindGames_TooManyPlayers() {
        service.addGame(new BoardGame(1, "Catan", 2, 15.0));
        List<BoardGame> results = service.findGamesByPlayers(10);
        assertTrue(results.isEmpty()); // Nie ma gier na 10 osób
    }
    @Test
    void testFindGames_ExcludeRented() {
        service.addGame(new BoardGame(1, "Catan", 4, 15.0));
        service.registerUser(101);
        service.rentGame(1, 101); // Wypożyczamy jedyną grę
        List<BoardGame> results = service.findGamesByPlayers(2);
        assertTrue(results.isEmpty()); // Gra powinna zniknąć z wyników wyszukiwania
    }
    @Test
    void testFindGames_InvalidInput() {
        assertTrue(service.findGamesByPlayers(-1).isEmpty());
    }
}