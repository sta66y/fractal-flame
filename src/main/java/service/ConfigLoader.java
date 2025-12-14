package service;

import model.TransformationConfig;
import model.TransformationType;
import reader.JsonReader;
import model.AffineParams;
import model.AppConfig;
import model.Config;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class ConfigLoader {

    public static AppConfig mergeWithCli(
        Path configPath,
        int width, int height,
        long seed,
        long iterationCount,
        Path output,
        int threads,
        List<AffineParams> affineParams,
        List<TransformationConfig> transformationConfigs,
        double gamma,
        Map<TransformationType, String> customColors

    ) throws Exception {
        AppConfig config;

        if (configPath == null) {
            config = new AppConfig(
                width, height, seed, iterationCount,
                output, threads,
                affineParams, transformationConfigs,
                gamma, customColors
            );
        } else {
            Config json = JsonReader.readJson(configPath);
            config = new AppConfig(
                json.getSize().width(),
                json.getSize().height(),
                json.getSeed(),
                json.getIterationCount(),
                json.getOutputPath(),
                json.getThreads(),
                json.getAffineParams(),
                json.getTransformations(),
                json.getGamma(),
                json.getCustomColors()
            );
        }

        InputValidator.validate(config);
        return config;
    }
}
