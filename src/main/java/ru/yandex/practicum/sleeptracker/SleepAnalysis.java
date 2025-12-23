package ru.yandex.practicum.sleeptracker;

import java.util.List;
import java.util.function.Function;

public interface SleepAnalysis<T> extends Function<List<SleepingSession>, SleepAnalysisResult<T>> { }
