package lab6_sqa.demo;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class QuadraticEquationEEDTTest {

    private final QuadraticEquation eq = new QuadraticEquation();

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "TC001, 0,   0,   0,  NOT_QUADRATIC",
        "TC002, 0,  50, 100,  NOT_QUADRATIC",
        "TC003, 1,   5,   1,  REAL_ROOTS",
        "TC004, 2,  10,   3,  REAL_ROOTS",
        "TC005, 1,   2,   1,  EQUAL_ROOTS",
        "TC006, 100, 100, 25,  EQUAL_ROOTS",
        "TC007, 1,   1,   1,  IMAGINARY_ROOTS",
        "TC008, 100, 0, 100,  IMAGINARY_ROOTS"
    })
    void testDetermineRootNature_ExtendedEntry(String tcId, int a, int b, int c, String expected) {
        RootNature actual = eq.determineRootNature(a, b, c);
        String status = actual == RootNature.valueOf(expected) ? "Pass" : "Fail";
        System.out.println(tcId + " -> " + actual + " (" + status + ")");
        assertEquals(RootNature.valueOf(expected), actual);
    }
}