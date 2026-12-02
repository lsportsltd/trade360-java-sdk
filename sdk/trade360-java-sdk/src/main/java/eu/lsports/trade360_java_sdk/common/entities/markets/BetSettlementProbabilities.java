package eu.lsports.trade360_java_sdk.common.entities.markets;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.annotation.Nullable;

/**
 * Settlement outcome probabilities of an Asian Handicap bet.
 * Only the outcomes that apply to the bet's line are set, the others are {@code null}.
 */
public class BetSettlementProbabilities {

    /**
     * The probability that the bet is settled as a win.
     */
    @Nullable @JsonProperty("p_win") public Double pWin;

    /**
     * The probability that the bet is settled as a half win.
     */
    @Nullable @JsonProperty("p_half_win") public Double pHalfWin;

    /**
     * The probability that the bet is settled as a push (refund).
     */
    @Nullable @JsonProperty("p_push") public Double pPush;

    /**
     * The probability that the bet is settled as a half lose.
     */
    @Nullable @JsonProperty("p_half_lose") public Double pHalfLose;

    /**
     * The probability that the bet is settled as a lose.
     */
    @Nullable @JsonProperty("p_lose") public Double pLose;
}
