package lab6_sqa.demo;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class QuadraticEquationLEDTTest {

    private final QuadraticEquation eq = new QuadraticEquation();

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "TC001, 1,   5,   1,  REAL_ROOTS",
        "TC002, 1,  10,   3,  REAL_ROOTS",
        "TC003, 1, 100,   1,  REAL_ROOTS",
        "TC004, 0,   0,   0,  NOT_QUADRATIC",
        "TC005, 0,   0,  50,  NOT_QUADRATIC",
        "TC006, 0,   0, 100,  NOT_QUADRATIC",
        "TC007, 0,   5,  10,  NOT_QUADRATIC",
        "TC008, 0, 100,   0,  NOT_QUADRATIC",
        "TC009, 1,   2,   1,  EQUAL_ROOTS",
        "TC010, 4,   4,   1,  EQUAL_ROOTS",
        "TC011, 1,   1,   1,  IMAGINARY_ROOTS",
        "TC012, 5,   2,   5,  IMAGINARY_ROOTS",
        "TC013, 100, 1, 100,  IMAGINARY_ROOTS"
    })
    void testDetermineRootNature_LimitedEntry(String tcId, int a, int b, int c, String expected) {
        RootNature actual = eq.determineRootNature(a, b, c);
        String status = actual == RootNature.valueOf(expected) ? "Pass" : "Fail";
        System.out.println(tcId + " -> " + actual + " (" + status + ")");
        assertEquals(RootNature.valueOf(expected), actual);
    }
}