package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * Модель JSON конфигурации приложения.
 * Аннотации JsonProperty обеспечивают десериализацию из JSON.
 */
public class Config {
    private Size size;

    @JsonProperty(value = "iteration_count")
    private int iterationCount;

    @JsonProperty(value = "output_path")
    private Path outputPath;

    private Integer threads;

    private Long seed;

    @JsonProperty(value = "functions", required = true)
    private List<TransformationConfig> transformations;

    @JsonProperty(value = "affine_params")
    private List<AffineParams> affineParams;

    @JsonProperty(value = "gamma")
    private Double gamma = 2.2;

    @JsonProperty(value = "enable_gamma")
    private Boolean gammaCorrectionEnabled;

    @JsonProperty(value = "symmetry_level")
    private Integer symmetryLevel;

    private Map<TransformationType, String> customColors;

    public Size getSize() {
        return size;
    }

    public void setSize(Size size) {
        this.size = size;
    }

    public Integer getIterationCount() {
        return iterationCount;
    }

    public void setIterationCount(Integer iterationCount) {
        this.iterationCount = iterationCount;
    }

    public Path getOutputPath() {
        return outputPath;
    }

    public void setOutputPath(Path outputPath) {
        this.outputPath = outputPath;
    }

    public Integer getThreads() {
        return threads;
    }

    public void setThreads(Integer threads) {
        this.threads = threads;
    }

    public Long getSeed() {
        return seed;
    }

    public void setSeed(Long seed) {
        this.seed = seed;
    }

    public List<TransformationConfig> getTransformations() {
        return transformations;
    }

    public void setTransformations(List<TransformationConfig> transformations) {
        this.transformations = transformations;
    }

    public List<AffineParams> getAffineParams() {
        return affineParams;
    }

    public void setAffineParams(List<AffineParams> affineParams) {
        this.affineParams = affineParams;
    }

    public Double getGamma() {
        return gamma;
    }

    public void setGamma(Double gamma) {
        this.gamma = gamma;
    }

    public Boolean isGammaCorrectionEnabled() {
        return gammaCorrectionEnabled;
    }

    public void setGammaCorrectionEnabled(Boolean gammaCorrectionEnabled) {
        this.gammaCorrectionEnabled = gammaCorrectionEnabled;
    }

    public Integer getSymmetryLevel() {
        return symmetryLevel;
    }

    public void setSymmetryLevel(Integer symmetryLevel) {
        this.symmetryLevel = symmetryLevel;
    }

    public Map<TransformationType, String> getCustomColors() {
        return customColors;
    }

    public void setCustomColors(Map<TransformationType, String> customColors) {
        this.customColors = customColors;
    }
}
