package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BadQualityCountAnalysisTest {

    @Test
    void empty_isZero() {
        assertEquals(0L, new BadQualityCountAnalysis().apply(List.of()).value());
    }

    @Test
    void countsBadOnly() {
        var a = new SleepingSession(LocalDateTime.of(2025,10,1,22,0), LocalDateTime.of(2025,10,2,6,0), SleepQuality.BAD);
        var b = new SleepingSession(LocalDateTime.of(2025,10,2,23,0), LocalDateTime.of(2025,10,3,7,0), SleepQuality.NORMAL);
        var c = new SleepingSession(LocalDateTime.of(2025,10,3,23,0), LocalDateTime.of(2025,10,4,7,0), SleepQuality.BAD);
        assertEquals(2L, new BadQualityCountAnalysis().apply(List.of(a, b, c)).value());
    }
}
