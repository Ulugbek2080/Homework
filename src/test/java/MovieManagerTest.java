import org.example.MovieManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class MovieManagerTest {

    @Test
    void AddMovies() {
        MovieManager manager = new MovieManager();
        manager.add("1");
        manager.add("2");
        manager.add("3");
        String[] expected = {"1", "2", "3"};
        assertArrayEquals(expected, manager.findAll());
    }

    @Test
    void LastFiveMovies() {
        MovieManager manager = new MovieManager();
        for (int i = 1; i < 8; i++){
            manager.add("" + i);
        }
        String[] expected = {"7", "6", "5", "4", "3"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    void MoviesWhenLessThanLimit() {
        MovieManager manager = new MovieManager();
        manager.add("1");
        manager.add("2");
        manager.add("3");
        String[] expected = {"3", "2", "1"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    void CustomLimit() {
        MovieManager manager = new MovieManager(3);
        manager.add("1");
        manager.add("2");
        manager.add("3");
        manager.add("4");
        manager.add("5");
        String[] expected = {"5", "4", "3"};
        assertArrayEquals(expected, manager.findLast());
    }

    @Test
    void EmptyArray() {
        MovieManager manager = new MovieManager();
        assertArrayEquals(new String[0], manager.findLast());
    }
}