package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.*;

import java.util.Comparator;
import java.util.List;

public class MinDurationAnalysis implements SleepAnalysis<Long> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        long min = sessions.stream()
                .map(SleepingSession::durationMinutes)
                .min(Comparator.naturalOrder())
                .orElse(0L);
        return new SleepAnalysisResult<>("Min session duration (minutes)", min);
    }
}
