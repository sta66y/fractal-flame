package model;

import java.nio.file.Path;
import java.util.List;

public record AppConfig(
    int width,
    int height,
    double seed,
    long iterationCount,
    Path outputPath,
    int threadCount,
    List<AffineParams> affineParams,
    List<TransformationConfig> transformationConfigs
) {}
