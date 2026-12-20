package eu.lsports.trade360_java_sdk.common.entities.markets;

import jakarta.annotation.Nullable;

/**
 * The {@code Bet} class represents a bet in a market.
 */
public class Bet extends BaseBet {
    /**
    * The provider bet ID.
    * This can be {@code null} if not set.
    */
    @Nullable
    public String providerBetId;

    @Nullable
    public float calculatedMargin;

    /**
     * The probability that the bet is settled as a push (refund).
     * This can be {@code null} when not applicable.
     */
    @Nullable
    public Double pushProbability;

    /**
     * The probability that the bet is settled as a half win.
     * This can be {@code null} when not applicable.
     */
    @Nullable
    public Double halfWinProbability;

    /**
     * The probability that the bet is settled as a half lose.
     * This can be {@code null} when not applicable.
     */
    @Nullable
    public Double halfLossProbability;
}
