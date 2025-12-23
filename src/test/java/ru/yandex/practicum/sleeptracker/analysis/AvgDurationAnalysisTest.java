package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AvgDurationAnalysisTest {

    @Test
    void empty_isZero() {
        assertEquals(0.0, new AvgDurationAnalysis().apply(List.of()).value(), 1e-9);
    }

    @Test
    void avgCorrect() {
        var a = new SleepingSession(LocalDateTime.of(2025,10,1,22,0), LocalDateTime.of(2025,10,2,6,0), SleepQuality.GOOD); // 480
        var b = new SleepingSession(LocalDateTime.of(2025,10,3,14,0), LocalDateTime.of(2025,10,3,15,0), SleepQuality.NORMAL); // 60
        assertEquals(270.0, new AvgDurationAnalysis().apply(List.of(a, b)).value(), 1e-9);
    }
}
