package service;

import reader.JsonReader;
import model.AffineParams;
import model.AppConfig;
import model.Config;
import java.nio.file.Path;
import java.util.List;

public class ConfigLoader {
    public static AppConfig mergeWithCli(
        Path configPath,
        int width, int height,
        double seed,
        long iterationCount,
        Path output,
        int threads,
        List<AffineParams> affineParams,
        List<String> transformationStrings
    ) throws Exception {

        if (configPath == null) {
            return new AppConfig(width, height, seed, iterationCount, output, threads, affineParams, transformationStrings);
        }

        Config json = JsonReader.readJson(configPath);

        return new AppConfig(
            json.getSize().width(),
            json.getSize().height(),
            json.getSeed(),
            json.getIterationCount(),
            json.getOutputPath(),
            json.getThreads(),
            affineParams != null ? affineParams : json.getAffineParams(),
            transformationStrings != null ? transformationStrings : json.getTransformations()
        );
    }
}
