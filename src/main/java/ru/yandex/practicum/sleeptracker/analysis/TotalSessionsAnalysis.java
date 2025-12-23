package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.*;

import java.util.List;

public class TotalSessionsAnalysis implements SleepAnalysis<Long> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        return new SleepAnalysisResult<>("Total sleep sessions", (long) sessions.size());
    }
}
