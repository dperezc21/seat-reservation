package org.test.utils;

import java.time.Duration;

public class ThreadSleep {

    public static void sleep(int seconds) {
        try {
            Duration duration = Duration.ofSeconds(seconds);
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
