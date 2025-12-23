package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class InsomniaNightsAnalysisTest {

    @Test
    void noSessions_zero() {
        assertEquals(0L, new InsomniaNightsAnalysis().apply(List.of()).value());
    }

    @Test
    void crossesMidnight_hasNightSleep_notInsomnia() {
        var s = new SleepingSession(
                LocalDateTime.of(2025,10,1,23,0),
                LocalDateTime.of(2025,10,2,3,0),
                SleepQuality.NORMAL
        );
        assertEquals(0L, new InsomniaNightsAnalysis().apply(List.of(s)).value());
    }

    @Test
    void onlyAfterSeven_isInsomnia() {
        var s = new SleepingSession(
                LocalDateTime.of(2025,10,2,7,0),
                LocalDateTime.of(2025,10,2,11,0),
                SleepQuality.GOOD
        );
        assertEquals(1L, new InsomniaNightsAnalysis().apply(List.of(s)).value());
    }

    @Test
    void sleepTwoToSeven_notInsomnia() {
        var s = new SleepingSession(
                LocalDateTime.of(2025,10,2,2,0),
                LocalDateTime.of(2025,10,2,7,0),
                SleepQuality.GOOD
        );
        assertEquals(0L, new InsomniaNightsAnalysis().apply(List.of(s)).value());
    }

    @Test
    void firstStartsAfterNoon_shiftsStartNight() {
        var s1 = new SleepingSession(
                LocalDateTime.of(2025,10,1,17,0),
                LocalDateTime.of(2025,10,1,23,0),
                SleepQuality.NORMAL
        );
        var s2 = new SleepingSession(
                LocalDateTime.of(2025,10,2,12,0),
                LocalDateTime.of(2025,10,2,12,10),
                SleepQuality.NORMAL
        );
        assertEquals(1L, new InsomniaNightsAnalysis().apply(List.of(s1, s2)).value());
    }


    @Test
    void acrossMonthBoundary_countsCorrectly() {
        var s = new SleepingSession(
                LocalDateTime.of(2025,10,31,23,0),
                LocalDateTime.of(2025,11,1,5,0),
                SleepQuality.GOOD
        );
        assertEquals(0L, new InsomniaNightsAnalysis().apply(List.of(s)).value());
    }
}
