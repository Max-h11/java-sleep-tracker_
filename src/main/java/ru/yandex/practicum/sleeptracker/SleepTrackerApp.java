package ru.yandex.practicum.sleeptracker;

import ru.yandex.practicum.sleeptracker.analysis.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class SleepTrackerApp {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    private final List<SleepAnalysis<?>> analyses = List.of(
            new TotalSessionsAnalysis(),
            new MinDurationAnalysis(),
            new MaxDurationAnalysis(),
            new AvgDurationAnalysis(),
            new BadQualityCountAnalysis(),
            new InsomniaNightsAnalysis(),
            new ChronotypeAnalysis()
    );

    public static void main(String[] args) throws IOException {
        new SleepTrackerApp().run(args);
    }

    public void run(String[] args) throws IOException {
        if (args == null || args.length == 0) {
            System.out.println("Usage: SleepTrackerApp <path-to-sleep-log-file>");
            return;
        }

        List<SleepingSession> sessions = readSessions(Path.of(args[0]));

        analyses.stream()
                .map(a -> a.apply(sessions))
                .forEach(r -> System.out.println(r.description() + ": " + r.value()));
    }

    private List<SleepingSession> readSessions(Path path) throws IOException {
        try (var lines = Files.lines(path)) {
            return lines
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(this::parseLine)
                    .toList();
        }
    }


    private SleepingSession parseLine(String line) {
        String[] parts = line.split(";");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Bad line: " + line);
        }
        LocalDateTime start = LocalDateTime.parse(parts[0].trim(), FMT);
        LocalDateTime end = LocalDateTime.parse(parts[1].trim(), FMT);
        SleepQuality q = SleepQuality.valueOf(parts[2].trim());

        if (!end.isAfter(start)) {
            throw new IllegalArgumentException("End must be after start: " + line);
        }
        return new SleepingSession(start, end, q);
    }
}
