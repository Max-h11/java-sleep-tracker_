package ru.yandex.practicum.sleeptracker.analysis;

import ru.yandex.practicum.sleeptracker.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static ru.yandex.practicum.sleeptracker.analysis.InsomniaNightsAnalysis.overlapsNightWindow;

public class ChronotypeAnalysis implements SleepAnalysis<Chronotype> {

    @Override
    public SleepAnalysisResult<Chronotype> apply(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult<>("User chronotype", Chronotype.DOVE);
        }

        Map<Chronotype, Long> counts = sessions.stream()
                .flatMap(s -> nightDatesOverlapped(s).stream()
                        .map(d -> mainNightSessionForDate(sessions, d)))
                .flatMap(Optional::stream)
                .map(this::classifyNight)
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()));

        Chronotype winner = chooseWinner(counts);
        return new SleepAnalysisResult<>("User chronotype", winner);
    }

    private List<LocalDate> nightDatesOverlapped(SleepingSession s) {
        LocalDate startDate = s.start().toLocalDate();
        LocalDate endDate = s.end().toLocalDate();

        return java.util.stream.Stream.iterate(startDate, d -> !d.isAfter(endDate), d -> d.plusDays(1))
                .filter(d -> overlapsNightWindow(s, d))
                .toList();
    }

    private Optional<SleepingSession> mainNightSessionForDate(List<SleepingSession> sessions, LocalDate nightDate) {
        return sessions.stream()
                .filter(s -> overlapsNightWindow(s, nightDate))
                .min(Comparator.comparing(SleepingSession::start));
    }

    private Chronotype classifyNight(SleepingSession s) {
        int bed = bedtimeMinutesAdjusted(s.start().toLocalTime());
        int wake = s.end().toLocalTime().toSecondOfDay() / 60;

        boolean owl = bed > 23 * 60 && wake > 9 * 60;
        boolean lark = bed < 22 * 60 && wake < 7 * 60;

        if (owl) return Chronotype.OWL;
        if (lark) return Chronotype.LARK;
        return Chronotype.DOVE;
    }

    private int bedtimeMinutesAdjusted(LocalTime t) {
        int m = t.toSecondOfDay() / 60;
        return (m < 12 * 60) ? m + 24 * 60 : m;
    }

    private Chronotype chooseWinner(Map<Chronotype, Long> counts) {
        long owl = counts.getOrDefault(Chronotype.OWL, 0L);
        long lark = counts.getOrDefault(Chronotype.LARK, 0L);
        long dove = counts.getOrDefault(Chronotype.DOVE, 0L);

        long max = java.util.stream.Stream.of(owl, lark, dove).max(Long::compareTo).orElse(0L);
        long howManyMax = java.util.stream.Stream.of(owl, lark, dove).filter(v -> v == max).count();

        if (howManyMax != 1) return Chronotype.DOVE;
        if (owl == max) return Chronotype.OWL;
        if (lark == max) return Chronotype.LARK;
        return Chronotype.DOVE;
    }
}
