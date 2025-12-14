package service;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import model.AffineParams;
import model.AppConfig;
import model.Config;
import model.TransformationConfig;
import model.TransformationType;
import reader.JsonReader;

public class ConfigLoader {

    public static AppConfig mergeWithCli(
            Path configPath,
            int width,
            int height,
            long seed,
            long iterationCount,
            Path output,
            int threads,
            List<AffineParams> affineParams,
            List<TransformationConfig> transformationConfigs,
            double gamma,
            Map<TransformationType, String> customColors,
            boolean enableGamma,
            int symmetryLevel)
            throws Exception {

        Config jsonConfig = null;
        if (configPath != null) {
            jsonConfig = JsonReader.readJson(configPath);
        }

        AppConfig config;

        if (jsonConfig != null) {
            config = new AppConfig(
                    jsonConfig.getSize() != null ? jsonConfig.getSize().width() : width,
                    jsonConfig.getSize() != null ? jsonConfig.getSize().height() : height,
                    jsonConfig.getSeed() != null ? jsonConfig.getSeed() : seed,
                    jsonConfig.getIterationCount() != null ? jsonConfig.getIterationCount() : iterationCount,
                    jsonConfig.getOutputPath() != null ? jsonConfig.getOutputPath() : output,
                    jsonConfig.getThreads() != null ? jsonConfig.getThreads() : threads,
                    jsonConfig.getAffineParams() != null ? jsonConfig.getAffineParams() : affineParams,
                    jsonConfig.getTransformations() != null ? jsonConfig.getTransformations() : transformationConfigs,
                    jsonConfig.getGamma() != null ? jsonConfig.getGamma() : gamma,
                    jsonConfig.getCustomColors() != null ? jsonConfig.getCustomColors() : customColors,
                    jsonConfig.isGammaCorrectionEnabled() != null ? jsonConfig.isGammaCorrectionEnabled() : enableGamma,
                    jsonConfig.getSymmetryLevel() != null ? jsonConfig.getSymmetryLevel() : symmetryLevel);
        } else {
            config = new AppConfig(
                    width, height,
                    seed, iterationCount,
                    output, threads,
                    affineParams, transformationConfigs,
                    gamma, customColors,
                    enableGamma, symmetryLevel);
        }

        InputValidator.validate(config);
        return config;
    }
}
