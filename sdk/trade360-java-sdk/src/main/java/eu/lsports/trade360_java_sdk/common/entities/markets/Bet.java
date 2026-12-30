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
     * {@code null} when the message leaves the field out, because it does not apply
     * or the value is not available. A real zero is {@code 0.0}.
     * If a newer market update for the same bet has {@code null} here,
     * any earlier value no longer applies.
     */
    @Nullable
    public Double pushProbability;

    /**
     * The probability that the bet is settled as a half win.
     * {@code null} when the message leaves the field out, because it does not apply
     * or the value is not available. A real zero is {@code 0.0}.
     * If a newer market update for the same bet has {@code null} here,
     * any earlier value no longer applies.
     */
    @Nullable
    public Double halfWinProbability;

    /**
     * The probability that the bet is settled as a half loss.
     * {@code null} when the message leaves the field out, because it does not apply
     * or the value is not available. A real zero is {@code 0.0}.
     * If a newer market update for the same bet has {@code null} here,
     * any earlier value no longer applies.
     */
    @Nullable
    public Double halfLossProbability;
}
