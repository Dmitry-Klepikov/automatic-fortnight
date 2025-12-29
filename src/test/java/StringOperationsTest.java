import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringOperationsTest {

    @Test
    void testReverse() {
        // Обычные строки
        assertEquals("cba", StringOperations.reverse("abc"));
        assertEquals("54321", StringOperations.reverse("12345"));
        assertEquals("привет", StringOperations.reverse("тевирп"));

        // Граничные случаи
        assertEquals("", StringOperations.reverse(""));
        assertEquals("a", StringOperations.reverse("a"));

        // Специальные символы
        assertEquals("!@#$%", StringOperations.reverse("%$#@!"));

        // null безопасность
        assertNull(StringOperations.reverse(null));
    }

    @Test
    void testCountChar() {
        // Обычные случаи
        assertEquals(3, StringOperations.countChar("hello world", 'l'));
        assertEquals(2, StringOperations.countChar("Java is great", 'a'));
        assertEquals(0, StringOperations.countChar("Hello", 'x'));

        // Регистрозависимость
        assertEquals(1, StringOperations.countChar("Hello", 'H'));
        assertEquals(0, StringOperations.countChar("Hello", 'h'));

        // Специальные символы
        assertEquals(3, StringOperations.countChar("a,b,c,d", ','));

        // Граничные случаи
        assertEquals(0, StringOperations.countChar("", 'a'));
        assertEquals(0, StringOperations.countChar(null, 'a'));
    }

    @Test
    void testIsNumeric() {
        // Числовые строки
        assertTrue(StringOperations.isNumeric("12345"));
        assertTrue(StringOperations.isNumeric("0"));
        assertTrue(StringOperations.isNumeric("999999999"));

        // Нечисловые строки
        assertFalse(StringOperations.isNumeric("123abc"));
        assertFalse(StringOperations.isNumeric("12.34"));
        assertFalse(StringOperations.isNumeric("-123"));
        assertFalse(StringOperations.isNumeric(" 123 "));
        assertFalse(StringOperations.isNumeric(""));

        // Граничные случаи
        assertFalse(StringOperations.isNumeric(null));
        assertFalse(StringOperations.isNumeric(""));

        // Символы Unicode
        assertFalse(StringOperations.isNumeric("١٢٣")); // Арабские цифры
    }

    @Test
    void testRemoveSpaces() {
        // Удаление всех пробелов
        assertEquals("HelloWorld", StringOperations.removeSpaces("Hello World"));
        assertEquals("JavaProgramming", StringOperations.removeSpaces("Java Programming"));

        // Множественные пробелы
        assertEquals("TestString", StringOperations.removeSpaces("Test    String"));

        // Пробелы в начале и конце
        assertEquals("NoSpaces", StringOperations.removeSpaces("  No Spaces  "));

        // Табуляции и другие пробельные символы
        assertEquals("TabTest", StringOperations.removeSpaces("Tab\tTest"));
        assertEquals("NewLineTest", StringOperations.removeSpaces("New\nLine\rTest"));

        // Граничные случаи
        assertEquals("", StringOperations.removeSpaces(""));
        assertEquals("", StringOperations.removeSpaces("     "));
    }

    @Test
    void testSimplified() {
        // Обычные случаи
        assertEquals("Hello World", StringOperations.simplified("  Hello World  "));
        assertEquals("Test String", StringOperations.simplified("Test    String"));
        assertEquals("A B C", StringOperations.simplified(" A  B  C "));

        // Табуляции и переносы строк
        assertEquals("Line One Two", StringOperations.simplified(" Line\tOne\nTwo  "));

        // Граничные случаи
        assertEquals("", StringOperations.simplified(""));
        assertEquals("", StringOperations.simplified("   "));
        assertNull(StringOperations.simplified(null));

        // Крайние пробелы
        assertEquals("No extra spaces", StringOperations.simplified("\tNo extra spaces\n"));
    }
}