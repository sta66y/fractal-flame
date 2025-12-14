package render.transformation;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.AffineParams;
import model.AppConfig;
import model.TransformationConfig;
import model.TransformationType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import service.ColorPalette;

/** Фабрика для создания списка трансформаций из конфигурации. */
public class TransformationFactory {
    private static final Logger logger = LogManager.getLogger(TransformationFactory.class);

    public static List<Transformation> build(AppConfig config, ColorPalette palette) throws IOException {
        if (config.transformationConfigs() == null) {
            throw new IOException("Не выбраны трансформации");
        }

        logger.info("Создание трансформаций...");

        List<Transformation> list = new ArrayList<>();

        for (int i = 0; i < config.transformationConfigs().size(); i++) {
            TransformationConfig transformationConfig =
                    config.transformationConfigs().get(i);
            TransformationType type = transformationConfig.type();
            double weight = transformationConfig.weight();
            AffineParams params = getAffine(config, i);

            list.add(type.create(weight, palette.getColor(type), new AffineTransformation(params)));
        }

        logger.info("Создано {} преобразований", list.size());
        return list;
    }

    private static AffineParams getAffine(AppConfig config, int index) {
        List<AffineParams> params = config.affineParams();
        if (params == null) return AffineParams.create();
        if (params.size() == 1) return params.getFirst();
        return params.get(index);
    }
}
