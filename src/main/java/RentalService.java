import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RentalService {
    // Lista wszystkich gier w systemie
    private List<BoardGame> games = new ArrayList<>();
    // Zbiór zarejestrowanych ID użytkowników
    private Set<Integer> activeUsers = new HashSet<>();

    // FUNKCJA 1: Dodawanie gry do systemu
    public boolean addGame(BoardGame game) {
        if (game == null || game.getPricePerDay() <= 0 || game.getTitle() == null || game.getTitle().isEmpty()) {
            return false;
        }
        return games.add(game);
    }

    // FUNKCJA 2: Rejestracja użytkownika (ID musi być dodatnie i unikalne)
    public boolean registerUser(int userId) {
        if (userId <= 0 || activeUsers.contains(userId)) return false;
        return activeUsers.add(userId);
    }

    // FUNKCJA 3: Wypożyczanie gry
    public boolean rentGame(int gameId, int userId) {
        // Sprawdź czy użytkownik jest zarejestrowany
        if (!activeUsers.contains(userId)) return false;

        for (BoardGame g : games) {
            // Sprawdź czy ID się zgadza i czy gra jest wolna
            if (g.getId() == gameId && g.isAvailable()) {
                g.setAvailable(false); // Zmień status na zajęty
                return true;
            }
        }
        return false; // Gra nie istnieje lub jest już zajęta
    }

    // FUNKCJA 4: Obliczanie kosztu wypożyczenia
    public double calculateCost(int days, double dailyPrice) {
        if (days <= 0 || dailyPrice <= 0) return 0.0;

        double total = days * dailyPrice;
        // Rabat 15% jeśli wypożyczenie trwa dłużej niż tydzień
        if (days > 7) {
            total *= 0.85;
        }
        return total;
    }

    // FUNKCJA 5: Wyszukiwanie dostępnych gier po liczbie graczy
    public List<BoardGame> findGamesByPlayers(int players) {
        if (players <= 0) return new ArrayList<>();

        return games.stream()
                .filter(g -> g.getMaxPlayers() >= players && g.isAvailable())
                .collect(Collectors.toList());
    }
}