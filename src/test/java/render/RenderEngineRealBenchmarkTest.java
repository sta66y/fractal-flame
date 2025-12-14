package render;

import model.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import render.transformation.*;
import service.ColorPalette;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class RenderEngineRealBenchmarkTest {

    private AppConfig createBenchmarkConfig(int width, int height, long iterations,
                                            int threadCount, int symmetryLevel) {
        return new AppConfig(
            width, height,
            12345L, iterations,
            Path.of("benchmark_result.png"),
            threadCount,
            null,
            List.of(
                new TransformationConfig(TransformationType.LINEAR, 1.0),
                new TransformationConfig(TransformationType.SWIRL, 0.7),
                new TransformationConfig(TransformationType.SINUSOIDAL, 0.5)
            ),
            2.2,
            Map.of(TransformationType.LINEAR, "#FF0000",
                TransformationType.SWIRL, "#00FF00",
                TransformationType.SINUSOIDAL, "#0000FF"),
            true,
            symmetryLevel
        );
    }

    @Test
    @DisplayName("Реальный бенчмарк: сравнение производительности потоков")
    @Timeout(value = 120, unit = TimeUnit.SECONDS)
    void benchmark_ThreadsComparison() throws Exception {

        long totalIterations = 10000000;
        int[] threadCounts = {1, 2, 4, 8};
        long[] executionTimes = new long[threadCounts.length];

        System.out.printf("\nКонфигурация: %,d итераций, 1920x1080, симметрия 1\n", totalIterations);
        System.out.println("Трансформации: linear(1.0), swirl(0.7), sinusoidal(0.5)");
        System.out.println("-".repeat(60));

        for (int i = 0; i < threadCounts.length; i++) {
            int threads = threadCounts[i];

            AppConfig config = createBenchmarkConfig(
                1920, 1080, totalIterations, threads, 1
            );

            ColorPalette palette = new ColorPalette(config);
            List<Transformation> transformations = TransformationFactory.build(config, palette);
            RenderEngine renderEngine = new RenderEngine(transformations, config);

            System.out.printf("\nЗапуск с %d потоком(ами)... ", threads);
            long startTime = System.nanoTime();

            Histogram histogram = renderEngine.render(config);

            long endTime = System.nanoTime();
            executionTimes[i] = TimeUnit.NANOSECONDS.toMillis(endTime - startTime);

            System.out.printf("Завершено за %,d мс", executionTimes[i]);
            System.out.printf(" (%,.0f итераций/сек)",
                totalIterations / (executionTimes[i] / 1000.0));

            assertTrue(histogram.getMaxHitCount() > 0, "Должны быть отрендерены точки");
        }

        printResultsTable(threadCounts, executionTimes, totalIterations);
    }

    private void printResultsTable(int[] threadCounts, long[] times, long totalIterations) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("РЕЗУЛЬТАТЫ БЕНЧМАРКА");
        System.out.println("=".repeat(60));
        System.out.println("Всего итераций: " + String.format("%,d", totalIterations));
        System.out.println("Размер: 1920x1080");
        System.out.println("Симметрия: уровень 1");
        System.out.println("-".repeat(60));
        System.out.println("Потоки | Время (мс) | Скорость (итер/сек) | Ускорение");
        System.out.println("-".repeat(60));

        for (int i = 0; i < threadCounts.length; i++) {
            double speed = totalIterations / (times[i] / 1000.0);
            double speedup = (double) times[0] / times[i];

            System.out.printf("  %2d   | %9d  | %18.0f  | %8.2fx ",
                threadCounts[i], times[i], speed, speedup);
            System.out.println();
        }
    }
}
