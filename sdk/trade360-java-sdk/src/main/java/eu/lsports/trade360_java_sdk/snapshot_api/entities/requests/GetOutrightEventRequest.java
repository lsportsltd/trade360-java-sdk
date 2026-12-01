package eu.lsports.trade360_java_sdk.snapshot_api.entities.requests;

import jakarta.annotation.Nullable;

import java.time.Instant;

/**
 * Represents a request to get a snapshot of data.
 *
 * @param timestamp The timestamp of the snapshot in UTC, sent as Unix milliseconds
 * @param fromDate The start date for the snapshot in UTC, sent as Unix milliseconds
 * @param toDate The end date for the snapshot in UTC, sent as Unix milliseconds
 * @param sports The IDs of the sports
 * @param locations The IDs of the locations
 * @param leagues The IDs of the leagues
 * @param tournaments The IDs of the tournaments
 * @param fixtures The IDs of the fixtures
 * @param markets The IDs of the markets
 */
public final record GetOutrightEventRequest(
    @Nullable Instant timestamp,
    @Nullable Instant fromDate,
    @Nullable Instant toDate,
    @Nullable Iterable<Integer> sports,
    @Nullable Iterable<Integer> locations,
    @Nullable Iterable<Integer> leagues,
    @Nullable Iterable<Integer> tournaments,
    @Nullable Iterable<Integer> fixtures,
    @Nullable Iterable<Integer> markets) {
}