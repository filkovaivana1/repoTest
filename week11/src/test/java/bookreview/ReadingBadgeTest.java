package bookreview;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

// Task 1. ReadingBadge is correct. Write the tests that would catch a mistake at any boundary.
class ReadingBadgeTest {

    @Test
    void zeroBooksGiveNoBadge() {
        assertEquals("none", ReadingBadge.badgeFor(0));
    }

    @Test
    void oneBookMakesAReader() { assertEquals("reader", ReadingBadge.badgeFor(1)); }

    @Test
    void fourBooksAreStillAReader() { assertEquals("reader", ReadingBadge.badgeFor(4));}

    @Test
    void fiveBooksMakeABookworm() { assertEquals("bookworm", ReadingBadge.badgeFor(5));}

    @Test
    void nineBooksAStillABookworm() { assertEquals("bookworm", ReadingBadge.badgeFor(9));}

    @Test
    void tenBooksMakeALegend() { assertEquals("legend", ReadingBadge.badgeFor(10));}

    @Test
    void aNegativeNumberIsRefused() { assertThrows(IllegalArgumentException.class, () -> ReadingBadge.badgeFor(-1)); }


    // TODO one test for each boundary: 1, 4, 5, 9 and 10.
    // TODO one test that a negative number is refused. Use assertThrows.
}
