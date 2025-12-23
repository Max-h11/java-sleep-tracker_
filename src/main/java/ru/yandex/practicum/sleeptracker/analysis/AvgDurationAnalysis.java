package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.*;

import java.util.List;

public class AvgDurationAnalysis implements SleepAnalysis<Double> {
    @Override
    public SleepAnalysisResult<Double> apply(List<SleepingSession> sessions) {
        double avg = sessions.stream()
                .mapToLong(SleepingSession::durationMinutes)
                .average()
                .orElse(0.0);
        return new SleepAnalysisResult<>("Avg session duration (minutes)", avg);
    }
}
