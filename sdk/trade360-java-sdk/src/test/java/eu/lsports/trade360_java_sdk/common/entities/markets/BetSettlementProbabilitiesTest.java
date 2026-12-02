package eu.lsports.trade360_java_sdk.common.entities.markets;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class BetSettlementProbabilitiesTest {

    private final ObjectMapper mapper = new ObjectMapper()
        .setPropertyNamingStrategy(PropertyNamingStrategies.UPPER_CAMEL_CASE)
        .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    @Test
    void betKeepsTheSettlementProbabilitiesThatAreSet() throws Exception {
        String json = "{\"Id\":1,\"Name\":\"1\",\"BaseLine\":\"-0.25\","
            + "\"SettlementProbabilities\":{\"p_win\":0.42,\"p_half_lose\":0.25,\"p_lose\":0.33}}";

        Bet bet = mapper.readValue(json, Bet.class);

        assertNotNull(bet.settlementProbabilities);
        assertEquals(0.42, bet.settlementProbabilities.pWin);
        assertNull(bet.settlementProbabilities.pHalfWin);
        assertNull(bet.settlementProbabilities.pPush);
        assertEquals(0.25, bet.settlementProbabilities.pHalfLose);
        assertEquals(0.33, bet.settlementProbabilities.pLose);
    }

    @Test
    void betReadsEveryOutcome() throws Exception {
        String json = "{\"Id\":1,\"SettlementProbabilities\":"
            + "{\"p_win\":0.1,\"p_half_win\":0.2,\"p_push\":0.3,\"p_half_lose\":0.15,\"p_lose\":0.25}}";

        Bet bet = mapper.readValue(json, Bet.class);

        assertEquals(0.1, bet.settlementProbabilities.pWin);
        assertEquals(0.2, bet.settlementProbabilities.pHalfWin);
        assertEquals(0.3, bet.settlementProbabilities.pPush);
        assertEquals(0.15, bet.settlementProbabilities.pHalfLose);
        assertEquals(0.25, bet.settlementProbabilities.pLose);
    }

    @Test
    void betWithoutSettlementProbabilitiesLeavesItNull() throws Exception {
        Bet bet = mapper.readValue("{\"Id\":1,\"Name\":\"1\"}", Bet.class);

        assertNull(bet.settlementProbabilities);
    }
}
