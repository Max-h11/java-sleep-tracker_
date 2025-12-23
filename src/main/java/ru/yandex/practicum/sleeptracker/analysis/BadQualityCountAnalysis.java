package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.*;

import java.util.List;

public class BadQualityCountAnalysis implements SleepAnalysis<Long> {
    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        long bad = sessions.stream()
                .filter(s -> s.quality() == SleepQuality.BAD)
                .count();
        return new SleepAnalysisResult<>("Sessions with BAD quality", bad);
    }
}
