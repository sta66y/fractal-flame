package model;

import com.fasterxml.jackson.annotation.JsonProperty;
import render.transformation.Transformation;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;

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
    private double seed;
    @JsonProperty(value = "functions", required = true)
    private Set<Transformation> transformations;
    @JsonProperty(value = "affine_params", required = true)
    private AffineParams affineParams;

    public Size getSize() { return size; }
    public void setSize(Size size) { this.size = size; }

    public int getIterationCount() { return iterationCount; }
    public void setIterationCount(int iterationCount) { this.iterationCount = iterationCount; }

    public Path getOutputPath() { return outputPath; }
    public void setOutputPath(Path outputPath) { this.outputPath = outputPath; }

    public int getThreads() { return threads; }
    public void setThreads(int threads) { this.threads = threads; }

    public double getSeed() { return seed; }
    public void setSeed(double seed) { this.seed = seed; }

    public Set<Transformation> getTransformations() { return transformations; }
    public void setTransformations(Set<Transformation> transformations) { this.transformations = transformations; }

    public AffineParams getAffineParams() { return affineParams; }
    public void setAffineParams(AffineParams affineParams) { this.affineParams = affineParams; }
}
