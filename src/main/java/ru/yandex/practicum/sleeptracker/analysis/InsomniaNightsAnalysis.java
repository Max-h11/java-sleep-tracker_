package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class InsomniaNightsAnalysis implements SleepAnalysis<Long> {

    @Override
    public SleepAnalysisResult<Long> apply(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult<>("Insomniac nights (00:00-06:00 no sleep)", 0L);
        }

        SleepingSession first = sessions.stream()
                .min(Comparator.comparing(SleepingSession::start))
                .orElseThrow();

        SleepingSession last = sessions.stream()
                .max(Comparator.comparing(SleepingSession::end))
                .orElseThrow();

        LocalDate startNightDate = first.start().toLocalDate()
                .plusDays(first.start().toLocalTime().isAfter(LocalTime.NOON) ? 1 : 0);

        LocalDate endNightDate = last.end().toLocalDate();

        if (startNightDate.isAfter(endNightDate)) {
            return new SleepAnalysisResult<>("Insomniac nights (00:00-06:00 no sleep)", 0L);
        }

        long nightsTotal = ChronoUnit.DAYS.between(startNightDate, endNightDate) + 1;

        long nightsWithSleep = Stream.iterate(startNightDate, d -> !d.isAfter(endNightDate), d -> d.plusDays(1))
                .filter(d -> sessions.stream().anyMatch(s -> overlapsNightWindow(s, d)))
                .count();

        long insomnia = nightsTotal - nightsWithSleep;

        return new SleepAnalysisResult<>("Insomniac nights (00:00-06:00 no sleep)", insomnia);
    }

    public static boolean overlapsNightWindow(SleepingSession s, LocalDate nightDate) {
        LocalDateTime nightStart = nightDate.atStartOfDay();
        LocalDateTime nightEnd = nightDate.atTime(6, 0);
        return s.start().isBefore(nightEnd) && s.end().isAfter(nightStart);
    }
}
