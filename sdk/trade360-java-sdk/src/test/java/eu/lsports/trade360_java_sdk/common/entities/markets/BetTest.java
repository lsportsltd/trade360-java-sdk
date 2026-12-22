package eu.lsports.trade360_java_sdk.common.entities.markets;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BetTest {
    private final ObjectMapper mapper = new ObjectMapper()
        .setPropertyNamingStrategy(PropertyNamingStrategies.UPPER_CAMEL_CASE)
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    @Test
    void testFieldAssignmentAndNullability() {
        Bet bet = new Bet();
        assertNull(bet.providerBetId);
        bet.providerBetId = "bet123";
        bet.calculatedMargin = 5.5f;
        assertEquals("bet123", bet.providerBetId);
        assertEquals(5.5f, bet.calculatedMargin);
    }

    @Test
    void testFlatSettlementProbabilitiesArePopulated() throws Exception {
        String json = "{\"Id\":1,\"Name\":\"1\",\"BaseLine\":\"-0.25\",\"Probability\":0.9,"
            + "\"PushProbability\":0.25,\"HalfWinProbability\":0.42,\"HalfLossProbability\":0.08}";

        Bet bet = mapper.readValue(json, Bet.class);

        assertEquals(0.25, bet.pushProbability);
        assertEquals(0.42, bet.halfWinProbability);
        assertEquals(0.08, bet.halfLossProbability);
        assertEquals(0.9, bet.probability);
    }

    @Test
    void testFlatSettlementProbabilitiesExplicitNulls() throws Exception {
        String json = "{\"Id\":1,\"Name\":\"1\","
            + "\"PushProbability\":null,\"HalfWinProbability\":null,\"HalfLossProbability\":null}";

        Bet bet = mapper.readValue(json, Bet.class);

        assertNull(bet.pushProbability);
        assertNull(bet.halfWinProbability);
        assertNull(bet.halfLossProbability);
    }

    @Test
    void testFlatSettlementProbabilitiesAbsent() throws Exception {
        Bet bet = mapper.readValue("{\"Id\":1,\"Name\":\"1\"}", Bet.class);

        assertNull(bet.pushProbability);
        assertNull(bet.halfWinProbability);
        assertNull(bet.halfLossProbability);
    }
}
