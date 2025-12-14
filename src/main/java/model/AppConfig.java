package model;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public record AppConfig(
        int width,
        int height,
        long seed,
        long iterationCount,
        Path outputPath,
        int threadCount,
        List<AffineParams> affineParams,
        List<TransformationConfig> transformationConfigs,
        double gamma,
        Map<TransformationType, String> customColors,
        boolean enableGamma,
        int symmetryLevel) {}
