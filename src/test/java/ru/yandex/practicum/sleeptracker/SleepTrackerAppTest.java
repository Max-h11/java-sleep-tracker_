package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class SleepTrackerAppTest {

    @Test
    void run_withNoArgs_printsUsage() throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream old = System.out;
        System.setOut(new PrintStream(out, true, StandardCharsets.UTF_8));

        try {
            new SleepTrackerApp().run(new String[]{});
        } finally {
            System.setOut(old);
        }

        String text = out.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("Usage:"), "Should print usage when no args provided");
    }

    @Test
    void run_withValidFile_printsResults() throws Exception {
        Path tmp = Files.createTempFile("sleep-log", ".txt");
        Files.writeString(tmp, """
                01.10.25 22:15;02.10.25 08:00;GOOD
                02.10.25 23:00;03.10.25 08:00;NORMAL
                03.10.25 14:30;03.10.25 15:20;NORMAL
                03.10.25 23:30;04.10.25 06:20;BAD
                """, StandardCharsets.UTF_8);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream old = System.out;
        System.setOut(new PrintStream(out, true, StandardCharsets.UTF_8));

        try {
            new SleepTrackerApp().run(new String[]{tmp.toString()});
        } finally {
            System.setOut(old);
            Files.deleteIfExists(tmp);
        }

        String text = out.toString(StandardCharsets.UTF_8);
        assertTrue(text.contains("Total sleep sessions"), "Should print total sessions result");
        assertTrue(text.contains("Min session duration"), "Should print min duration result");
        assertTrue(text.contains("Max session duration"), "Should print max duration result");
        assertTrue(text.contains("Avg session duration"), "Should print avg duration result");
        assertTrue(text.contains("Sessions with BAD quality"), "Should print bad quality count result");
        assertTrue(text.contains("Insomniac nights"), "Should print insomnia nights result");
        assertTrue(text.contains("User chronotype"), "Should print chronotype result");
    }
}
