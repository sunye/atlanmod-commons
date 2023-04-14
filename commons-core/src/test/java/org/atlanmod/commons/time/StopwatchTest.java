/*
 * Copyright (c) 2023 Atlanmod.
 *
 * All rights reserved. This program and the accompanying materials are made
 * available under the terms of the Eclipse Public License v2.0 which accompanies
 * this distribution, and is available at https://www.eclipse.org/legal/epl-2.0/
 */
package org.atlanmod.commons.time;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Stopwatch")
class StopwatchTest {

    @Test
    @DisplayName("Test create unstarted stopwatch")
    void testCreateUnstarted() {
        Stopwatch stopwatch = Stopwatch.createUnstarted();

        assertFalse(stopwatch.isRunning(), "Unstarted stopwatch should not be running");
        assertEquals(Duration.ZERO, stopwatch.elapsed(), "Unstarted stopwatch should have zero elapsed time");
    }

    @Test
    @DisplayName("Test create started stopwatch")
    void testCreateStarted() throws InterruptedException {
        Stopwatch stopwatch = Stopwatch.createStarted();

        assertTrue(stopwatch.isRunning(), "Started stopwatch should be running");
        Thread.sleep(100);
        assertTrue(stopwatch.elapsed().toMillis() >= 100, "Started stopwatch should have at least 100ms elapsed time");
    }

    @Test
    @DisplayName("Test start and stop stopwatch")
    void testStartAndStop() throws InterruptedException {
        Stopwatch stopwatch = Stopwatch.createUnstarted();

        stopwatch.start();
        assertTrue(stopwatch.isRunning(), "Started stopwatch should be running");
        Thread.sleep(100);
        stopwatch.stop();
        assertFalse(stopwatch.isRunning(), "Stopped stopwatch should not be running");
        assertTrue(stopwatch.elapsed().toMillis() >= 100, "Stopped stopwatch should have at least 100ms elapsed time");
    }

    @Test
    @DisplayName("Test reset stopwatch")
    void testReset() throws InterruptedException {
        Stopwatch stopwatch = Stopwatch.createStarted();

        Thread.sleep(100);
        stopwatch.reset();
        assertFalse(stopwatch.isRunning(), "Reset stopwatch should not be running");
        assertEquals(Duration.ZERO, stopwatch.elapsed(), "Reset stopwatch should have zero elapsed time");
    }

    @Test
    @DisplayName("Test elapsed time while running")
    void testElapsedWhileRunning() throws InterruptedException {
        Stopwatch stopwatch = Stopwatch.createStarted();

        Thread.sleep(100);
        assertTrue(stopwatch.elapsed().toMillis() >= 100, "Running stopwatch should have at least 100ms elapsed time");
    }

    @Test
    @DisplayName("Test elapsed time after stopping")
    void testElapsedAfterStopping() throws InterruptedException {
        Stopwatch stopwatch = Stopwatch.createStarted();

        Thread.sleep(100);
        stopwatch.stop();
        long elapsedMillis = stopwatch.elapsed().toMillis();
        assertTrue(elapsedMillis >= 100, "Stopped stopwatch should have at least 100ms elapsed time");

        Thread.sleep(100);
        assertEquals(elapsedMillis, stopwatch.elapsed().toMillis(), "Elapsed time should not change after stopping");
    }
}