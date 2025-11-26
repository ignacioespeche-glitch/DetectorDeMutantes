import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MutantServiceTest {

    private MutantService mutantService;

    @BeforeEach
    public void setUp() {
        mutantService = new MutantService();
    }

    @Test
    public void testIsMutant_ValidDNA_ReturnsTrue() {
        String[] dna = {
                "ATGCGA",
                "CAGTGC",
                "TTATGT",
                "AGAAGG",
                "CCCCTA",
                "TCACTG"
        };

        boolean result = mutantService.isMutant(dna);
        assertTrue(result);
    }

    // Puedes agregar más tests aquí según sea necesario.
}
