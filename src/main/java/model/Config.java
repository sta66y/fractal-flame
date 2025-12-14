package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Config {
    @JsonProperty(required = true)
    private Size size;
    @JsonProperty(value = "iteration_count", required = true)
    private int iterationCount;
    @JsonProperty(value = "output_path", required = true)
    private Path outputPath;
    @JsonProperty(required = true)
    private int threads;
    @JsonProperty(required = true)
    private long seed;
    @JsonProperty(value = "functions", required = true)
    private List<TransformationConfig> transformations;
    @JsonProperty(value = "affine_params", required = true)
    private List<AffineParams> affineParams;
    @JsonProperty(value = "gamma", required = true)
    private double gamma;
    private Map<TransformationType, String> customColors;

    public Size getSize() { return size; }
    public void setSize(Size size) { this.size = size; }

    public int getIterationCount() { return iterationCount; }
    public void setIterationCount(int iterationCount) { this.iterationCount = iterationCount; }

    public Path getOutputPath() { return outputPath; }
    public void setOutputPath(Path outputPath) { this.outputPath = outputPath; }

    public int getThreads() { return threads; }
    public void setThreads(int threads) { this.threads = threads; }

    public long getSeed() { return seed; }
    public void setSeed(long seed) { this.seed = seed; }

    public List<AffineParams> getAffineParams() {
        return affineParams;
    }

    public void setAffineParams(List<AffineParams> affineParams) {
        this.affineParams = affineParams;
    }

    public List<TransformationConfig> getTransformations() {
        return transformations;
    }

    public void setTransformations(List<TransformationConfig> transformations) {
        this.transformations = transformations;
    }

    public double getGamma() {
        return gamma;
    }

    public void setGamma(double gamma) {
        this.gamma = gamma;
    }

    public Map<TransformationType, String> getCustomColors() {
        return customColors;
    }

    public void setCustomColors(Map<TransformationType, String> customColors) {
        this.customColors = customColors;
    }
}
