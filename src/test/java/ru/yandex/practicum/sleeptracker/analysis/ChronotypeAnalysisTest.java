package ru.yandex.practicum.sleeptracker.analysis;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.sleeptracker.*;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ChronotypeAnalysisTest {

    @Test
    void empty_isDove() {
        assertEquals(Chronotype.DOVE, new ChronotypeAnalysis().apply(List.of()).value());
    }

    @Test
    void owlMajority() {
        var n1 = new SleepingSession(LocalDateTime.of(2025,10,1,23,30), LocalDateTime.of(2025,10,2,10,0), SleepQuality.GOOD); // owl
        var n2 = new SleepingSession(LocalDateTime.of(2025,10,2,0,30),  LocalDateTime.of(2025,10,2,9,30), SleepQuality.GOOD);  // owl (bed after midnight -> treated after 23)
        var n3 = new SleepingSession(LocalDateTime.of(2025,10,3,22,0),  LocalDateTime.of(2025,10,4,6,30), SleepQuality.GOOD);  // dove
        assertEquals(Chronotype.OWL, new ChronotypeAnalysis().apply(List.of(n1, n2, n3)).value());
    }

    @Test
    void larkMajority() {
        var n1 = new SleepingSession(LocalDateTime.of(2025,10,1,21,30), LocalDateTime.of(2025,10,2,6,30), SleepQuality.GOOD); // lark
        var n2 = new SleepingSession(LocalDateTime.of(2025,10,2,21,0),  LocalDateTime.of(2025,10,3,6,0),  SleepQuality.GOOD); // lark
        var n3 = new SleepingSession(LocalDateTime.of(2025,10,3,23,30), LocalDateTime.of(2025,10,4,10,0), SleepQuality.GOOD); // owl
        assertEquals(Chronotype.LARK, new ChronotypeAnalysis().apply(List.of(n1, n2, n3)).value());
    }

    @Test
    void tie_returnsDove() {
        var owl = new SleepingSession(LocalDateTime.of(2025,10,1,23,30), LocalDateTime.of(2025,10,2,10,0), SleepQuality.GOOD);
        var lark = new SleepingSession(LocalDateTime.of(2025,10,2,21,0),  LocalDateTime.of(2025,10,3,6,0),  SleepQuality.GOOD);
        assertEquals(Chronotype.DOVE, new ChronotypeAnalysis().apply(List.of(owl, lark)).value());
    }

    @Test
    void ignoresDayNapsAndInsomniaNights() {
        var nap = new SleepingSession(LocalDateTime.of(2025,10,2,14,0), LocalDateTime.of(2025,10,2,15,0), SleepQuality.GOOD);

        var owl = new SleepingSession(LocalDateTime.of(2025,10,2,23,30), LocalDateTime.of(2025,10,3,10,0), SleepQuality.GOOD);

        assertEquals(Chronotype.OWL, new ChronotypeAnalysis().apply(List.of(nap, owl)).value());
    }
}
