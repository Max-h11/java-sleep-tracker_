package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.*;

import java.util.Comparator;
import java.util.List;

public class MaxDurationAnalysis implements SleepAnalysis<Long> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        long max = sessions.stream()
                .map(SleepingSession::durationMinutes)
                .max(Comparator.naturalOrder())
                .orElse(0L);
        return new SleepAnalysisResult<>("Max session duration (minutes)", max);
    }
}
