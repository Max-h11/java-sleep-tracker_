package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TotalSessionsAnalysisTest {

    @Test
    void emptyList_isZero() {
        assertEquals(0L, new TotalSessionsAnalysis().apply(List.of()).value());
    }

    @Test
    void twoSessions_isTwo() {
        var s1 = new SleepingSession(LocalDateTime.of(2025,10,1,22,0), LocalDateTime.of(2025,10,2,6,0), SleepQuality.GOOD);
        var s2 = new SleepingSession(LocalDateTime.of(2025,10,2,23,0), LocalDateTime.of(2025,10,3,7,0), SleepQuality.NORMAL);
        assertEquals(2L, new TotalSessionsAnalysis().apply(List.of(s1, s2)).value());
    }
}
